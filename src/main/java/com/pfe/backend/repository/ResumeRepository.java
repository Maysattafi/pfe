package com.pfe.backend.repository;

import com.pfe.backend.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface  ResumeRepository extends JpaRepository<Resume,Integer>{
    Optional<Resume> findByCandidateId(String candidateId);
}
