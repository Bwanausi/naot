package com.interview.naot.service;

import com.interview.naot.dto.AuthResponse;
import com.interview.naot.dto.LoginDto;
import com.interview.naot.dto.UserRequestDto;
import com.interview.naot.dto.UserResponseDto;
import com.interview.naot.model.Role;
import com.interview.naot.model.User;
import com.interview.naot.model.UserPrincipal;
import com.interview.naot.repository.RoleRepository;
import com.interview.naot.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final RoleRepository repo;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserResponseDto addUser(UserRequestDto dto) {

        Set<Role> roles=dto.getRole().stream().map(r->repo.findByName(r).orElseThrow(()->new RuntimeException("No Role Found"))).collect(Collectors.toSet());
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(roles);

        User returned=repository.save(user);

        UserResponseDto newDto=new UserResponseDto();
        newDto.setId(returned.getId());
        newDto.setUsername(returned.getUsername());

        newDto.setRole(returned.getRole().stream().map(r->r.getName()).collect(Collectors.toSet()));

        return newDto;

    }

    public ResponseEntity<AuthResponse> verify(LoginDto user) {
        Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
        if (authentication.isAuthenticated()) {
            UserPrincipal ud=(UserPrincipal) authentication.getPrincipal();
            String token=jwtService.generateToken(ud);


            UserResponseDto udto=new UserResponseDto();
            //udto.setId(ud.getId());
            udto.setUsername(ud.getUsername());
           // udto.setEmail(ud.getEmail());
            udto.setRole(ud.getRoles().stream().map(r->r.getName()).collect(Collectors.toSet()));
           // udto.setPermissions(ud.getPermissionEnums());
            return ResponseEntity.ok(new AuthResponse(token,"Bearer",udto));
        } else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }
}
