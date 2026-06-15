package com.kalibyte.infraconsole.auth.mapper;

import com.kalibyte.infraconsole.auth.dto.*;
import com.kalibyte.infraconsole.auth.entity.Designation;
import com.kalibyte.infraconsole.auth.entity.Role;
import com.kalibyte.infraconsole.auth.entity.User;
import org.mapstruct.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true))
public interface AuthMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "enabled", constant = "true")
    @Mapping(target = "deleted", constant = "false")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "designation", ignore = true)
    User toEntity(UserRegistrationRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "designation", ignore = true)
    void updateEntityFromDto(UserUpdateRequest request, @MappingTarget User user);

    @Mapping(target = "roles", expression = "java(mapRoles(user.getRoles()))")
    @Mapping(target = "designation", source = "designation.title")
    UserResponse toResponse(User user);

    @Mapping(target = "id", ignore = true)
    Designation toEntity(DesignationRequest request);

    DesignationResponse toResponse(Designation designation);

    List<DesignationResponse> toResponseList(List<Designation> designations);

    default List<String> mapRoles(Set<Role> roles) {
        if (roles == null) return null;
        return roles.stream()
                .map(role -> role.getName().name())
                .collect(Collectors.toList());
    }
}
