package com.nexushr.domain.repository;

import com.nexushr.domain.model.EngagementScore;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EngagementScoreRepository extends JpaRepository<EngagementScore, Long> {
    Optional<EngagementScore> findTopByEmployeeIdOrderByCreatedAtDesc(Long employeeId);
}

