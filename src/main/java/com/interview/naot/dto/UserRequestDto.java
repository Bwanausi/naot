package com.interview.naot.dto;

import com.interview.naot.model.Role;
import com.interview.naot.model.RoleEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDto {

    private String username;
    private String password;
    private Set<RoleEnum> role;
}
