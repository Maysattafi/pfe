package com.pfe.backend.repository;

import com.pfe.backend.model.Internship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface InternshipRepository extends JpaRepository<Internship,Integer>{    }
