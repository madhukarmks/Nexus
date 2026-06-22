package com.nexushr.domain.repository;

import com.nexushr.domain.model.Employee;
import com.nexushr.domain.model.EmploymentStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByEmployeeCode(String employeeCode);

    List<Employee> findByStatus(EmploymentStatus status);

    long countByStatus(EmploymentStatus status);
}

