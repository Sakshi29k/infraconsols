package com.kalibyte.infraconsole.auth.controller;

import com.kalibyte.infraconsole.common.audit.enums.AuditAction;
import com.kalibyte.infraconsole.auth.dto.DesignationRequest;
import com.kalibyte.infraconsole.auth.dto.DesignationResponse;
import com.kalibyte.infraconsole.auth.service.AuthService;
import com.kalibyte.infraconsole.common.annotation.LoggableAction;
import com.kalibyte.infraconsole.common.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/designations")
@RequiredArgsConstructor
public class DesignationController {

    private final AuthService authService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @LoggableAction(value = "Create new designation", action = AuditAction.CREATE_DESIGNATION, entityType = "DESIGNATION")
    public ResponseEntity<ApiResponse<DesignationResponse>> createDesignation(@Valid @RequestBody DesignationRequest request) {
        DesignationResponse response = authService.createDesignation(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Designation created successfully", response));
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    @LoggableAction(value = "Retrieve all designations", action = AuditAction.GET_ALL_DESIGNATIONS, entityType = "DESIGNATION")
    public ResponseEntity<ApiResponse<List<DesignationResponse>>> getAllDesignations() {
        List<DesignationResponse> designations = authService.getAllDesignations();
        return ResponseEntity.ok(ApiResponse.success("Designations retrieved successfully", designations));
    }
}
