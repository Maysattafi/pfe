package com.pfe.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "ai_evaluations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AIEvaluation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private Double overallScore;
    private Double technicalScore;
    private Double educationScore;
    private Double experienceScore;
    private String recommendation;

    @Temporal(TemporalType.DATE)
    private Date evaluationDate;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "interview_id")
    private Interview interview;
}
