package com.nexushr.domain.repository;

import com.nexushr.domain.model.EmployeeWorkflow;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeWorkflowRepository extends JpaRepository<EmployeeWorkflow, Long> {
    List<EmployeeWorkflow> findByEmployeeId(Long employeeId);
}

