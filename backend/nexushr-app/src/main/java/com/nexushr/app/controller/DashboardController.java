package com.nexushr.app.controller;

import com.nexushr.common.web.ApiResponse;
import com.nexushr.domain.dto.DashboardDtos;
import com.nexushr.domain.service.DashboardApplicationService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    private final DashboardApplicationService dashboardApplicationService;

    public DashboardController(DashboardApplicationService dashboardApplicationService) {
        this.dashboardApplicationService = dashboardApplicationService;
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<DashboardDtos.AdminDashboardResponse> admin() {
        return ApiResponse.success(dashboardApplicationService.admin(), "Admin dashboard fetched");
    }

    @GetMapping("/manager")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<DashboardDtos.ManagerDashboardResponse> manager(@RequestParam Long employeeId) {
        return ApiResponse.success(dashboardApplicationService.manager(employeeId), "Manager dashboard fetched");
    }

    @GetMapping("/employee")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ApiResponse<DashboardDtos.EmployeeDashboardResponse> employee(@RequestParam Long employeeId) {
        return ApiResponse.success(dashboardApplicationService.employee(employeeId), "Employee dashboard fetched");
    }
}

