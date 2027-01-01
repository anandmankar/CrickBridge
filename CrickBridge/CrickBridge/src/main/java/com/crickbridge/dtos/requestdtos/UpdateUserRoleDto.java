package com.crickbridge.dtos.requestdtos;

import com.crickbridge.entities.Role;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserRoleDto {

    @NotNull(message = "Role is required")
    private Role role;
}