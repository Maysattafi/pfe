//
package com.pfe.backend.repository;

import com.pfe.backend.model.Application;
import com.pfe.backend.repository.ApplicationRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository

public interface ApplicationRepository extends JpaRepository<Application, String> {
    Optional<Application> findByCandidate_Id(String s);
}
