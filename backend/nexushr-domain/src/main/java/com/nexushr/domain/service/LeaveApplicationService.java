package com.nexushr.domain.service;

import com.nexushr.common.exception.ResourceNotFoundException;
import com.nexushr.domain.dto.LeaveDtos;
import com.nexushr.domain.model.Employee;
import com.nexushr.domain.model.LeaveRequest;
import com.nexushr.domain.model.LeaveStatus;
import com.nexushr.domain.repository.EmployeeRepository;
import com.nexushr.domain.repository.LeaveRequestRepository;
import java.time.temporal.ChronoUnit;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LeaveApplicationService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;

    public LeaveApplicationService(LeaveRequestRepository leaveRequestRepository, EmployeeRepository employeeRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.employeeRepository = employeeRepository;
    }

    public List<LeaveDtos.LeaveResponse> list(Long employeeId) {
        return leaveRequestRepository.findByEmployeeId(employeeId).stream().map(this::toResponse).toList();
    }

    @Transactional
    public LeaveDtos.LeaveResponse apply(LeaveDtos.LeaveRequestCommand command) {
        Employee employee = employeeRepository.findById(command.employeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        LeaveRequest leaveRequest = new LeaveRequest();
        leaveRequest.setEmployee(employee);
        leaveRequest.setStartDate(command.startDate());
        leaveRequest.setEndDate(command.endDate());
        leaveRequest.setLeaveType(command.leaveType());
        leaveRequest.setReason(command.reason());
        return toResponse(leaveRequestRepository.save(leaveRequest));
    }

    @Transactional
    public LeaveDtos.LeaveResponse approve(Long leaveRequestId, boolean approved) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveRequestId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found"));
        leaveRequest.setStatus(approved ? LeaveStatus.APPROVED : LeaveStatus.REJECTED);
        return toResponse(leaveRequestRepository.save(leaveRequest));
    }

    public long leaveBalance(Long employeeId) {
        long approvedDays = leaveRequestRepository.findByEmployeeId(employeeId).stream()
                .filter(request -> request.getStatus() == LeaveStatus.APPROVED)
                .mapToLong(request -> ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate()) + 1)
                .sum();
        return Math.max(0, 24 - approvedDays);
    }

    private LeaveDtos.LeaveResponse toResponse(LeaveRequest leaveRequest) {
        return new LeaveDtos.LeaveResponse(
                leaveRequest.getId(),
                leaveRequest.getEmployee().getId(),
                leaveRequest.getStartDate(),
                leaveRequest.getEndDate(),
                leaveRequest.getLeaveType(),
                leaveRequest.getStatus()
        );
    }
}

