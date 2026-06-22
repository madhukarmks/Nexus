package com.nexushr.domain.repository;

import com.nexushr.domain.model.LeaveRequest;
import com.nexushr.domain.model.LeaveStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
    List<LeaveRequest> findByEmployeeId(Long employeeId);

    long countByStatus(LeaveStatus status);
}

