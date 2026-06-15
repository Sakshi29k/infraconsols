package com.kalibyte.infraconsole.auth.controller;

import com.kalibyte.infraconsole.common.audit.enums.AuditAction;
import com.kalibyte.infraconsole.auth.dto.UserRegistrationRequest;
import com.kalibyte.infraconsole.auth.dto.UserResponse;
import com.kalibyte.infraconsole.auth.dto.UserUpdateRequest;
import com.kalibyte.infraconsole.auth.entity.enums.RoleName;
import com.kalibyte.infraconsole.auth.service.AuthService;
import com.kalibyte.infraconsole.common.annotation.LoggableAction;
import com.kalibyte.infraconsole.common.response.ApiResponse;
import com.kalibyte.infraconsole.common.response.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class UserManagementController {

    private final AuthService authService;

    @PostMapping("/create-user")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @LoggableAction(value = "Create new user", action = AuditAction.USER_CREATED, entityType = "USER")
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@Valid @RequestBody UserRegistrationRequest request) {
        UserResponse createdUser = authService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("User created successfully", createdUser));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @LoggableAction(value = "Update user details", action = AuditAction.USER_UPDATED, entityType = "USER")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable UUID id,
            @Valid @RequestBody UserUpdateRequest request) {
        UserResponse updatedUser = authService.updateUser(id, request);
        return ResponseEntity.ok(ApiResponse.success("User updated successfully", updatedUser));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','HR','PROJECT_MANAGER')")
    @LoggableAction(value = "Retrieve all users", action = AuditAction.GET_ALL_USERS, entityType = "USER")
    public ResponseEntity<ApiResponse<PageResponse<UserResponse>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(
                ApiResponse.success("Users retrieved successfully", authService.getAllUsers(page, size))
        );
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    @LoggableAction(value = "Retrieve user by ID", action = AuditAction.GET_USER_BY_ID, entityType = "USER")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable UUID id) {

        return ResponseEntity.ok(
                ApiResponse.success("User retrieved successfully", authService.getUserById(id))
        );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @LoggableAction(value = "Delete user", action = AuditAction.USER_DELETED, entityType = "USER")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable UUID id) {

        authService.deleteUser(id);

        return ResponseEntity.ok(
                ApiResponse.success("User deleted successfully", null)
        );
    }

    // Endpoint to disable a user account
    @PatchMapping("/{id}/disable")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @LoggableAction(value = "Disable user account", action = AuditAction.USER_DISABLED, entityType = "USER")
    public ResponseEntity<ApiResponse<Void>> disableUser(@PathVariable UUID id) {

        authService.disableUser(id);

        return ResponseEntity.ok(
                ApiResponse.success("User disabled successfully", null)
        );
    }

    // Endpoint to enable a user account
    @PatchMapping("/{id}/enable")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @LoggableAction(value = "Enable user account", action = AuditAction.USER_ENABLED, entityType = "USER")
    public ResponseEntity<ApiResponse<Void>> enableUser(@PathVariable UUID id) {

        authService.enableUser(id);

        return ResponseEntity.ok(
                ApiResponse.success("User enable successfully", null)
        );
    }

    @GetMapping("/by-role")
    @PreAuthorize("hasAnyRole('ADMIN','HR','PROJECT_MANAGER','SALES_MANAGER')")
    @LoggableAction(value = "Retrieve users by role", action = AuditAction.GET_USERS_BY_ROLE, entityType = "USER")
    public ResponseEntity<ApiResponse<PageResponse<UserResponse>>> getAllUsersByRole(
            @RequestParam RoleName role,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(
                ApiResponse.success("Users retrieved successfully", authService.getUsersByRole(role, page, size))
        );
    }

}
