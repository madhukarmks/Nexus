package com.nexushr.domain.repository;

import com.nexushr.domain.model.SkillAnalysis;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillAnalysisRepository extends JpaRepository<SkillAnalysis, Long> {
    Optional<SkillAnalysis> findTopByEmployeeIdOrderByCreatedAtDesc(Long employeeId);
}

