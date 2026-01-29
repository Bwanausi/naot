package com.interview.naot.service;


import com.interview.naot.dto.RoleRequestDto;
import com.interview.naot.dto.RoleResponseDto;
import com.interview.naot.model.Role;
import com.interview.naot.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository repository;
    public RoleResponseDto addRole(RoleRequestDto dto) {
     Role role = new Role();
     role.setName(dto.getName());
     Role returned=repository.save(role);

     RoleResponseDto newDto=new RoleResponseDto();
     newDto.setId(returned.getId());
     newDto.setName(returned.getName().name());


     return newDto;


    }
}
