package com.pfe.backend.repository;

import com.pfe.backend.model.Interview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface InterviewRepository  extends JpaRepository<Interview,Integer>{
    Optional<Interview> findByApplicationId(String applicationId);
}
