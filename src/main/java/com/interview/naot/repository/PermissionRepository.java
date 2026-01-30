package com.interview.naot.repository;


import com.interview.naot.model.Permission;
import com.interview.naot.model.PermissionEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PermissionRepository extends JpaRepository<Permission,Long> {
    Optional<Permission> findByName(PermissionEnum perm);
}
