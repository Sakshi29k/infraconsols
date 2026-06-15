package com.kalibyte.infraconsole.auth.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private UUID id;
    private String name;
    private String email;
    private String phone;
    private String altPhone;
    private String gender;
    private String address;
    private String bankAccountNumber;
    private String bankIfsc;
    private String bankName;
    private String branchLocation;
    private LocalDate dateOfJoining;
    private boolean enabled;
    private String designation;
    private List<String> roles;
}

