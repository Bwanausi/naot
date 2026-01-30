package com.interview.naot.controller;


import com.interview.naot.dto.PermissionRequestDto;
import com.interview.naot.dto.PermissionResponseDto;
import com.interview.naot.service.PermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/permission")
public class PermissionController {
    private final PermissionService service;

    @PostMapping("/addpermission")
    public PermissionResponseDto addPermission(@RequestBody PermissionRequestDto dto){
     return service.addPermission(dto);
    }
}
