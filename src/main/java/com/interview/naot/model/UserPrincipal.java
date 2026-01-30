package com.interview.naot.model;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@RequiredArgsConstructor
public class UserPrincipal implements UserDetails {
    public final User user;
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
       Set<Role> role=user.getRole();
       Set<SimpleGrantedAuthority> authorities=new HashSet<>();

       role.forEach(r->{authorities.add(new SimpleGrantedAuthority("ROLE_"+r.getName()));
           r.getPermissions().forEach(p->authorities.add(new SimpleGrantedAuthority(p.getName().name())));

       });

       return authorities;
    }


    public Set<Role> getRoles(){
        return user.getRole();
    }
    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
