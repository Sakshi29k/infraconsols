package com.kalibyte.infraconsole.auth.dto;

import com.kalibyte.infraconsole.auth.entity.enums.RoleName;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserUpdateRequest {

    @NotBlank
    @Email
    private String email;

    private Set<RoleName> roles;

    private Long designationId;

    @NotBlank
    private String name;
    
    @NotBlank
    private String phone;
    
    @NotBlank
    private String address;

    private String altPhone;

    private String gender;

    private String bankAccountNumber;

    private String bankIfsc;

    private String bankName;

    private String branchLocation;

    @PastOrPresent
    private LocalDate dateOfJoining;

}
