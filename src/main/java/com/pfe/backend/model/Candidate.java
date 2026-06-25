package com.pfe.backend.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "candidates")
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder

@EqualsAndHashCode(callSuper = true)
public class Candidate extends User {

    private String university;
    private String degree;
    private String phone;
    private String linkedinUrl;
    private Double profileScore;
}