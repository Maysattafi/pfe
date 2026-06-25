package com.pfe.backend.repository;

import com.pfe.backend.model.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CandidateRepository   extends JpaRepository<Candidate,Integer> {
}
