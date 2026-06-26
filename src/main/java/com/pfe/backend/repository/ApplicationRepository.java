//
package com.pfe.backend.repository;

import com.pfe.backend.model.Application;
import com.pfe.backend.model.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository

public interface ApplicationRepository extends JpaRepository<Application, String> {
    List<Application> findByCandidateId(String candidateId);
    List<Application> findByInternshipId(String internshipId);
    List<Application> findByStatus(ApplicationStatus status);
    Boolean existsByCandidateIdAndInternshipId(String candidateId, String internshipId);
}
