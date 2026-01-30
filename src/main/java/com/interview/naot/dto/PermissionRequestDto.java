package com.interview.naot.dto;

import com.interview.naot.model.PermissionEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class PermissionRequestDto {
    private PermissionEnum name;
}
