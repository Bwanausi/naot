package com.interview.naot.dto;

import com.interview.naot.model.PermissionEnum;
import com.interview.naot.model.RoleEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RolePermissionDto {
    private RoleEnum role;
    private Set<PermissionEnum> permission;
}
