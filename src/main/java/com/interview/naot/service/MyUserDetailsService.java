package com.interview.naot.service;

import com.interview.naot.model.User;
import com.interview.naot.model.UserPrincipal;
import com.interview.naot.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MyUserDetailsService implements UserDetailsService {
    private final UserRepository repo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       Optional<User> user=repo.findByUsername(username);

       if(user.isPresent()){
           return new UserPrincipal(user.get());
       }

       throw new UsernameNotFoundException("USER NOT FOUND");
    }
}
