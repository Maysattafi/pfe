package com.pfe.backend.model;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
    @Table(name = "users") // "user" is a reserved word in PostgreSQL, so we use "users"
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
@SuperBuilder
@Inheritance(strategy = InheritanceType.JOINED) // Recruiter and Candidate will have their own tables linked to this one
    public class User {
        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        private String id;

        @Column(nullable = false)
        private String firstName;

        @Column(nullable = false)
        private String lastName;

        @Column(nullable = false, unique = true)
        private String email;

        @Column(nullable = false)
        private String password;

        @Enumerated(EnumType.STRING) // stores "ADMIN", "RECRUITER" or "CANDIDATE" in DB instead of 0, 1, 2
        @Column(nullable = false)
        private UserRole role;
    }
