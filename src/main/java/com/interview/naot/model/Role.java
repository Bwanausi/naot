package com.interview.naot.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true,nullable = false)
    @Enumerated(EnumType.STRING)
    private RoleEnum name;

    @ManyToMany(mappedBy = "role")
    @JsonBackReference
    private Set<User> user=new HashSet<>();


    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name="role_permission",
            joinColumns = @JoinColumn(name="role_id"),
    inverseJoinColumns = @JoinColumn(name="permission_id"))
    @JsonManagedReference
     private Set<Permission> permissions=new HashSet<>();
}
