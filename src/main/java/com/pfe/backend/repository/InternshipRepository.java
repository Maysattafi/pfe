package com.pfe.backend.repository;

import com.pfe.backend.model.Internship;
import com.pfe.backend.model.InternshipStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface InternshipRepository extends JpaRepository<Internship,Integer>{
    List<Internship> findByStatus(InternshipStatus status);
    List<Internship> findByCompanyId(String companyId);
    List<Internship> findByTitleContainingIgnoreCase(String keyword);
}
