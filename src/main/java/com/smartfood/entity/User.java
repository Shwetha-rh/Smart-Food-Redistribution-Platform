package com.smartfood.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    /* =========================
            PRIMARY KEY
    ========================= */

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /* =========================
            USER DETAILS
    ========================= */

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String phoneNumber;

    /* =========================
            USER ROLE
    ========================= */

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    /* =========================
            ACCOUNT STATUS
    ========================= */

    @Column(nullable = false)
    private boolean enabled;

}