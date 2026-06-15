package com.kalibyte.infraconsole.auth.service.impl;

import com.kalibyte.infraconsole.auth.dto.*;
import com.kalibyte.infraconsole.auth.entity.Designation;
import com.kalibyte.infraconsole.auth.entity.Role;
import com.kalibyte.infraconsole.auth.entity.User;
import com.kalibyte.infraconsole.auth.mapper.AuthMapper;
import com.kalibyte.infraconsole.auth.repository.DesignationRepository;
import com.kalibyte.infraconsole.auth.repository.RoleRepository;
import com.kalibyte.infraconsole.auth.repository.UserRepository;
import com.kalibyte.infraconsole.auth.security.token.CustomUserDetails;
import com.kalibyte.infraconsole.auth.security.token.JwtTokenProvider;
import com.kalibyte.infraconsole.auth.service.AuthService;
import com.kalibyte.infraconsole.auth.service.RefreshTokenService;
import com.kalibyte.infraconsole.common.annotation.LoggableAction;
import com.kalibyte.infraconsole.common.exception.BusinessException;
import com.kalibyte.infraconsole.common.response.PageResponse;
import com.kalibyte.infraconsole.common.util.PasswordValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final DesignationRepository designationRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthMapper authMapper;
    private final RefreshTokenService refreshTokenService;


    @Override
    public LoginResponse login(LoginRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        assert userDetails != null;
        User user = userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new BusinessException("User not found"));


        String jwt = tokenProvider.generateToken(userDetails);
        var refreshToken = refreshTokenService.createRefreshToken(user);

        List<String> roles = userDetails.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        return LoginResponse.builder()
                .token(jwt)
                .refreshToken(refreshToken.getToken())
                .id(userDetails.getId())
                .email(userDetails.getEmail())
                .roles(roles)
                .build();
    }

    @Override
    public TokenRefreshResponse refreshToken(TokenRefreshRequest request) {
        var oldRefreshToken = refreshTokenService.findByToken(request.getRefreshToken());
        var newRefreshToken = refreshTokenService.rotateToken(oldRefreshToken);
        User user = newRefreshToken.getUser();

        CustomUserDetails userDetails = CustomUserDetails.create(user);

        String token = tokenProvider.generateToken(userDetails);

        return TokenRefreshResponse.builder()
                .accessToken(token)
                .refreshToken(newRefreshToken.getToken())
                .build();
    }

    @Override
    public void logout(LogoutRequest request) {
        refreshTokenService.revokeToken(request.getRefreshToken());
    }

    @Override
    @LoggableAction("CREATE_USER")
    @Transactional
    public UserResponse createUser(UserRegistrationRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already exists");
        }

        if (!PasswordValidator.isValid(request.getPassword())) {
            throw new BusinessException(
                    "Password must be 8-20 characters long and include uppercase, lowercase, number and special character"
            );
        }

        var designation = designationRepository.findById(request.getDesignationId())
                .orElseThrow(() -> new BusinessException("Invalid designation"));

        User user = authMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setDesignation(designation);
        
        // Use roles explicitly passed from frontend
        Set<Role> roles = new HashSet<>();
        if (request.getRoles() != null && !request.getRoles().isEmpty()) {
            roles = request.getRoles().stream()
                    .map(name -> roleRepository.findByName(name)
                            .orElseThrow(() -> new BusinessException("Role not found: " + name)))
                    .collect(Collectors.toSet());
        }
        user.setRoles(roles);
        
        User savedUser = userRepository.save(user);

        return authMapper.toResponse(savedUser);
    }


    @Override
    @LoggableAction("UPDATE_USER")
    @Transactional
    public UserResponse updateUser(UUID id, UserUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException("User not found"));

        // If email is changing, check for uniqueness
        if (!user.getEmail().equalsIgnoreCase(request.getEmail()) && userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already exists");
        }

        authMapper.updateEntityFromDto(request, user);

        // Update designation if provided
        if (request.getDesignationId() != null) {
            var designation = designationRepository.findById(request.getDesignationId())
                    .orElseThrow(() -> new BusinessException("Invalid designation"));
            user.setDesignation(designation);
        }

        // Update roles only if explicitly passed from frontend
        if (request.getRoles() != null) {
            Set<Role> roles = request.getRoles().stream()
                    .map(name -> roleRepository.findByName(name)
                            .orElseThrow(() -> new BusinessException("Role not found: " + name)))
                    .collect(Collectors.toSet());
            user.setRoles(roles);
        }

        return authMapper.toResponse(userRepository.save(user));
    }

    @Override
    @LoggableAction("CHANGE_PASSWORD")
    public void changePassword(ChangePasswordRequest request) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !(authentication.getPrincipal() instanceof CustomUserDetails userDetails)) {
            throw new BusinessException("User not authenticated");
        }

        User user = userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new BusinessException("User not found"));

        // Verify current password
        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new BusinessException("Current password is incorrect");
        }

        // Prevent same password reuse
        if (passwordEncoder.matches(request.getNewPassword(), user.getPassword())) {
            throw new BusinessException("New password cannot be same as current password");
        }

        // Validate new password strength
        if (!PasswordValidator.isValid(request.getNewPassword())) {
            throw new BusinessException(
                    "Password must be 8-20 characters long and include uppercase, lowercase, number and special character"
            );
        }


        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
        refreshTokenService.deleteByUserId(user);
    }

    @Override
    public List<Role> getRoles() {
        return roleRepository.findAll();
    }

    @Override
    @LoggableAction("CREATE_DESIGNATION")
    public DesignationResponse createDesignation(DesignationRequest request) {
        Designation designation = authMapper.toEntity(request);
        return authMapper.toResponse(designationRepository.save(designation));
    }

    @Override
    public List<DesignationResponse> getAllDesignations() {
        return authMapper.toResponseList(designationRepository.findAll());
    }

    @Override
    public UserResponse getUserById(UUID id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException("User not found"));

        return authMapper.toResponse(user);
    }

    // Prevent users from deleting their own accounts
    @Override
    @LoggableAction("DELETE_USER")
    public void deleteUser(UUID id) {

        CustomUserDetails currentUser =
                (CustomUserDetails) Objects.requireNonNull(SecurityContextHolder.getContext()
                        .getAuthentication()).getPrincipal();

        assert currentUser != null;
        if (currentUser.getId().equals(id)) {
            throw new BusinessException("You cannot delete your own account");
        }

        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException("User not found"));

        userRepository.delete(user);
    }

    @Override
    @LoggableAction("DISABLE_USER")
    public void disableUser(UUID id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException("User not found"));

        user.setEnabled(false);
        userRepository.save(user);
    }

    @Override
    @LoggableAction("ENABLE_USER")
    public void enableUser(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException("User not found"));

        user.setEnabled(true);
        userRepository.save(user);
    }

    // Implement pagination for user listing
    @Override
    @LoggableAction("GET_ALL_USERS")
    public PageResponse<UserResponse> getAllUsers(int page, int size) {

        Page<User> users = userRepository.findAll(PageRequest.of(page, size));

        return PageResponse.from(users, authMapper::toResponse);
    }

    @Override
    public PageResponse<UserResponse> getUsersByRole(com.kalibyte.infraconsole.auth.entity.enums.RoleName role, int page, int size) {
        Page<User> users = userRepository.findAllByRoleName(role, PageRequest.of(page, size));
        return PageResponse.from(users, authMapper::toResponse);
    }
}
