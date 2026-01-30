package com.interview.naot.dto;

import com.interview.naot.model.PermissionEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PermissionResponseDto {
    private Long id;
    private PermissionEnum name;
}
