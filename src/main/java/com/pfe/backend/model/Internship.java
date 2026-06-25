package com.pfe.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "internships")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Internship {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String title;

    private String description;
    private String location;
    private Integer durationMonths;

    @Temporal(TemporalType.DATE)
    private Date postingDate;

    @Enumerated(EnumType.STRING)
    private InternshipStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;

    @OneToMany(mappedBy = "internship", cascade = CascadeType.ALL)
    private List<Application> applications;
}
