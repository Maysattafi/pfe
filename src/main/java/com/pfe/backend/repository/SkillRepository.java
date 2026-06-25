package com.pfe.backend.repository;

import com.pfe.backend.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
@Repository
public interface SkillRepository  extends JpaRepository<Resume,Integer>, JpaSpecificationExecutor<Resume> {
}
