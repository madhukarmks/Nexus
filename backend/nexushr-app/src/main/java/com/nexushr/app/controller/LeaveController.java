package com.nexushr.app.controller;

import com.nexushr.common.web.ApiResponse;
import com.nexushr.domain.dto.LeaveDtos;
import com.nexushr.domain.service.LeaveApplicationService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/leaves")
public class LeaveController {

    private final LeaveApplicationService leaveApplicationService;

    public LeaveController(LeaveApplicationService leaveApplicationService) {
        this.leaveApplicationService = leaveApplicationService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ApiResponse<List<LeaveDtos.LeaveResponse>> list(@RequestParam Long employeeId) {
        return ApiResponse.success(leaveApplicationService.list(employeeId), "Leave requests fetched");
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ApiResponse<LeaveDtos.LeaveResponse> apply(@Valid @RequestBody LeaveDtos.LeaveRequestCommand request) {
        return ApiResponse.success(leaveApplicationService.apply(request), "Leave request submitted");
    }

    @PostMapping("/{leaveRequestId}/approve")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<LeaveDtos.LeaveResponse> approve(@PathVariable Long leaveRequestId) {
        return ApiResponse.success(leaveApplicationService.approve(leaveRequestId, true), "Leave approved");
    }

    @PostMapping("/{leaveRequestId}/reject")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<LeaveDtos.LeaveResponse> reject(@PathVariable Long leaveRequestId) {
        return ApiResponse.success(leaveApplicationService.approve(leaveRequestId, false), "Leave rejected");
    }
}

