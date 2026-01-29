package com.interview.naot.controller;


import com.interview.naot.dto.UserRequestDto;
import com.interview.naot.dto.UserResponseDto;
import com.interview.naot.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping("/adduser")
    public UserResponseDto addUser(@RequestBody UserRequestDto dto){
        return service.addUser(dto);
    }
}
