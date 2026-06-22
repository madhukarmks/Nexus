package com.nexushr.app.controller;

import com.nexushr.common.web.ApiResponse;
import com.nexushr.domain.dto.AttendanceDtos;
import com.nexushr.domain.service.AttendanceApplicationService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class AttendanceController {

    private final AttendanceApplicationService attendanceApplicationService;

    public AttendanceController(AttendanceApplicationService attendanceApplicationService) {
        this.attendanceApplicationService = attendanceApplicationService;
    }

    @GetMapping("/attendance")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ApiResponse<List<AttendanceDtos.AttendanceResponse>> list(@RequestParam Long employeeId) {
        return ApiResponse.success(attendanceApplicationService.findByEmployee(employeeId), "Attendance fetched");
    }

    @PostMapping("/attendance/check-in")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ApiResponse<AttendanceDtos.AttendanceResponse> checkIn(@Valid @RequestBody AttendanceDtos.AttendanceActionRequest request) {
        return ApiResponse.success(attendanceApplicationService.checkIn(request.employeeId()), "Check-in recorded");
    }

    @PostMapping("/attendance/check-out")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ApiResponse<AttendanceDtos.AttendanceResponse> checkOut(@Valid @RequestBody AttendanceDtos.AttendanceActionRequest request) {
        return ApiResponse.success(attendanceApplicationService.checkOut(request.employeeId()), "Check-out recorded");
    }

    @PostMapping("/attendance/biometric-sync")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<AttendanceDtos.AttendanceResponse> biometricSync(@Valid @RequestBody AttendanceDtos.AttendanceActionRequest request) {
        return ApiResponse.success(attendanceApplicationService.biometricSync(request.employeeId()), "Biometric sync completed");
    }

    @GetMapping("/attendance/analytics")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<AttendanceDtos.AttendanceAnalytics> analytics() {
        return ApiResponse.success(attendanceApplicationService.analytics(), "Attendance analytics fetched");
    }
}

