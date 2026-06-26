package com.pfe.backend.repository;

import com.pfe.backend.model.Resume;
import com.pfe.backend.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface SkillRepository  extends JpaRepository<Resume,Integer>, JpaSpecificationExecutor<Resume> {
    List<Skill> findByCandidateId(String candidateId);
}
