package com.interview.naot.service;


import com.interview.naot.dto.RolePermissionDto;
import com.interview.naot.dto.RoleRequestDto;
import com.interview.naot.dto.RoleResponseDto;
import com.interview.naot.model.Permission;
import com.interview.naot.model.PermissionEnum;
import com.interview.naot.model.Role;
import com.interview.naot.model.RoleEnum;
import com.interview.naot.repository.PermissionRepository;
import com.interview.naot.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository repository;
    private final PermissionRepository repo;
//    public RoleResponseDto addRole(RoleRequestDto dto) {
//     Role role = new Role();
//     role.setName(dto.getName());
//     Role returned=repository.save(role);
//
//     RoleResponseDto newDto=new RoleResponseDto();
//     newDto.setId(returned.getId());
//     newDto.setName(returned.getName().name());
//
//
//     return newDto;
//
//
//    }

    public Role addRole(RolePermissionDto dto){
        Role role = repository.findByName(dto.getRole())
                .orElseGet(() -> {
                    Role newRole = new Role();
                    newRole.setName(dto.getRole());
                    return newRole;
                });
        Set<Permission> permissions=dto.getPermission().stream().map(p->repo.findByName(p).orElseThrow(()->new RuntimeException("No Permission Found"))).collect(Collectors.toSet());

        role.setPermissions(permissions);
        return repository.save(role);

    }
}
