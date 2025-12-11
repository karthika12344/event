package com.example.event.management.system.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;   // FIXED

    @Column(nullable = false)
    private String password;

    @Column(unique = true,nullable = false)
    private String username;  // Display name
}
