package com.kalibyte.infraconsole.auth.service;

import com.kalibyte.infraconsole.auth.dto.*;
import com.kalibyte.infraconsole.auth.entity.Role;
import com.kalibyte.infraconsole.common.response.PageResponse;

import java.util.List;
import java.util.UUID;

public interface AuthService {

    LoginResponse login(LoginRequest request);

    TokenRefreshResponse refreshToken(TokenRefreshRequest request);

    void logout(LogoutRequest request);

    UserResponse createUser(UserRegistrationRequest request);

    UserResponse updateUser(UUID id, UserUpdateRequest request);

    void changePassword(ChangePasswordRequest request);

    List<Role> getRoles();

    DesignationResponse createDesignation(DesignationRequest request);

    List<DesignationResponse> getAllDesignations();

    UserResponse getUserById(UUID id);

    void deleteUser(UUID id);

    void disableUser(UUID id);

    void enableUser(UUID id);

    PageResponse<UserResponse> getAllUsers(int page, int size);

    PageResponse<UserResponse> getUsersByRole(com.kalibyte.infraconsole.auth.entity.enums.RoleName role, int page, int size);
}
