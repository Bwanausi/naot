package com.interview.naot.service;

import com.interview.naot.dto.PermissionRequestDto;
import com.interview.naot.dto.PermissionResponseDto;
import com.interview.naot.model.Permission;
import com.interview.naot.repository.PermissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PermissionService {
    private final PermissionRepository repository;
    public PermissionResponseDto addPermission(PermissionRequestDto dto) {
        Permission permission=new Permission();
        permission.setName(dto.getName());

        Permission saved=repository.save(permission);

        PermissionResponseDto newDto=new PermissionResponseDto();
        newDto.setId(saved.getId());
        newDto.setName(saved.getName());

        return newDto;
    }
}
