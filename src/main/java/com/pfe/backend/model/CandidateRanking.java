package com.pfe.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "candidate_rankings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CandidateRanking {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private Integer rank;
    private Integer rating;
    private Double finalScore;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id")
    private Application application;
}
