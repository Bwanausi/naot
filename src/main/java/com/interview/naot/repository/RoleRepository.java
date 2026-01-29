package com.interview.naot.repository;

import com.interview.naot.model.Role;
import com.interview.naot.model.RoleEnum;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {
    Optional<Role> findByName(RoleEnum role);
}
