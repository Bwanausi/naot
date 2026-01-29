package com.interview.naot.service;

import com.interview.naot.dto.UserRequestDto;
import com.interview.naot.dto.UserResponseDto;
import com.interview.naot.model.Role;
import com.interview.naot.model.User;
import com.interview.naot.repository.RoleRepository;
import com.interview.naot.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final RoleRepository repo;

    public UserResponseDto addUser(UserRequestDto dto) {

        Set<Role> roles=dto.getRole().stream().map(r->repo.findByName(r).orElseThrow(()->new RuntimeException("No Role Found"))).collect(Collectors.toSet());
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setRole(roles);

        User returned=repository.save(user);

        UserResponseDto newDto=new UserResponseDto();
        newDto.setId(returned.getId());
        newDto.setUsername(returned.getUsername());

        newDto.setRole(returned.getRole().stream().map(r->r.getName()).collect(Collectors.toSet()));

        return newDto;

    }
}
