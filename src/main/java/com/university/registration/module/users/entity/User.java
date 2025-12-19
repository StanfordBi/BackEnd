package com.university.registration.module.users.entity;

import com.university.registration.common.constants.Role;
import com.university.registration.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@ToString(exclude = {"passwordHash"})
public class User extends BaseEntity {
    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String passwordHash;
    private String email;
    @Column(name = "full_name")
    private String fullName;

    @Enumerated(EnumType.STRING)
    private Role role; // e.g., "STUDENT", "ADMIN"

}
