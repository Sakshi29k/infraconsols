package com.kalibyte.infraconsole.project.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class ProjectResponseDto {

    private Long id;
    private String projectName;
    private String aliasName;
    private String department;
    private String location;
    private String division;
    private String zone;
    private Double estimatedAmount;
    private Double emd;
    private Double projectFees;
    private LocalDate postedDate;
    private LocalDate endDate;
    private String description;
    private LocalDateTime createdAt;
    private List<ContactPersonResponseDto> contactPersons;

    public static class ContactPersonResponseDto {
        private Long id;
        private String name;
        private String email;
        private String phone1;

        public ContactPersonResponseDto(Long id, String name, String email, String phone1) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.phone1 = phone1;
        }

        public Long getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }

        public String getPhone1() {
            return phone1;
        }
    }

    public ProjectResponseDto(
            Long id,
            String projectName,
            String aliasName,
            String department,
            String location,
            String division,
            String zone,
            Double estimatedAmount,
            Double emd,
            Double projectFees,
            LocalDate postedDate,
            LocalDate endDate,
            String description,
            LocalDateTime createdAt,
            List<ContactPersonResponseDto> contactPersons
    ) {
        this.id = id;
        this.projectName = projectName;
        this.aliasName = aliasName;
        this.department = department;
        this.location = location;
        this.division = division;
        this.zone = zone;
        this.estimatedAmount = estimatedAmount;
        this.emd = emd;
        this.projectFees = projectFees;
        this.postedDate = postedDate;
        this.endDate = endDate;
        this.description = description;
        this.createdAt = createdAt;
        this.contactPersons = contactPersons;
    }

    public Long getId() {
        return id;
    }

    public String getProjectName() {
        return projectName;
    }

    public String getAliasName() {
        return aliasName;
    }

    public String getDepartment() {
        return department;
    }

    public String getLocation() {
        return location;
    }

    public String getDivision() {
        return division;
    }

    public String getZone() {
        return zone;
    }

    public Double getEstimatedAmount() {
        return estimatedAmount;
    }

    public Double getEmd() {
        return emd;
    }

    public Double getProjectFees() {
        return projectFees;
    }

    public LocalDate getPostedDate() {
        return postedDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<ContactPersonResponseDto> getContactPersons() {
        return contactPersons;
    }
}