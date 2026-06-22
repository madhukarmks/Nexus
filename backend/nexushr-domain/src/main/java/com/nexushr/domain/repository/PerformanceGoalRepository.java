package com.nexushr.domain.repository;

import com.nexushr.domain.model.PerformanceGoal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PerformanceGoalRepository extends JpaRepository<PerformanceGoal, Long> {
    List<PerformanceGoal> findByEmployeeId(Long employeeId);
}

