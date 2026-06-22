package com.nexushr.domain.repository;

import com.nexushr.domain.model.EmployeeDocument;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeDocumentRepository extends JpaRepository<EmployeeDocument, Long> {
    List<EmployeeDocument> findByEmployeeId(Long employeeId);
}

