package com.interview.naot.controller;


import com.interview.naot.dto.RolePermissionDto;
import com.interview.naot.dto.RoleRequestDto;
import com.interview.naot.dto.RoleResponseDto;
import com.interview.naot.model.Role;
import com.interview.naot.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/role")
@RequiredArgsConstructor
public class RoleController {


    private final RoleService service;

    @PostMapping("/addrole")
    public Role addRole(@RequestBody RolePermissionDto dto){
        return service.addRole(dto);
    }
}
