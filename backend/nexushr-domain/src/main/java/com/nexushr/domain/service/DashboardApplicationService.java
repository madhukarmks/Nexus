package com.nexushr.domain.service;

import com.nexushr.domain.dto.DashboardDtos;
import com.nexushr.domain.model.EmploymentStatus;
import com.nexushr.domain.model.LeaveStatus;
import com.nexushr.domain.repository.EmployeeRepository;
import com.nexushr.domain.repository.LeaveRequestRepository;
import com.nexushr.domain.repository.PayrollRecordRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DashboardApplicationService {

    private final EmployeeRepository employeeRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final PayrollRecordRepository payrollRecordRepository;
    private final PerformanceApplicationService performanceApplicationService;
    private final LeaveApplicationService leaveApplicationService;
    private final AiIntelligenceApplicationService aiIntelligenceApplicationService;

    public DashboardApplicationService(EmployeeRepository employeeRepository,
                                       LeaveRequestRepository leaveRequestRepository,
                                       PayrollRecordRepository payrollRecordRepository,
                                       PerformanceApplicationService performanceApplicationService,
                                       LeaveApplicationService leaveApplicationService,
                                       AiIntelligenceApplicationService aiIntelligenceApplicationService) {
        this.employeeRepository = employeeRepository;
        this.leaveRequestRepository = leaveRequestRepository;
        this.payrollRecordRepository = payrollRecordRepository;
        this.performanceApplicationService = performanceApplicationService;
        this.leaveApplicationService = leaveApplicationService;
        this.aiIntelligenceApplicationService = aiIntelligenceApplicationService;
    }

    public DashboardDtos.AdminDashboardResponse admin() {
        BigDecimal payrollThisMonth = payrollRecordRepository.findAll().stream()
                .map(record -> record.getNetPay())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new DashboardDtos.AdminDashboardResponse(
                List.of(
                        new DashboardDtos.DashboardMetric("Active Employees", String.valueOf(employeeRepository.countByStatus(EmploymentStatus.ACTIVE)), "+5%"),
                        new DashboardDtos.DashboardMetric("Pending Leave", String.valueOf(leaveRequestRepository.countByStatus(LeaveStatus.PENDING)), "-2%"),
                        new DashboardDtos.DashboardMetric("Payroll Run", payrollThisMonth.toPlainString(), "+8%")
                ),
                payrollThisMonth,
                leaveRequestRepository.countByStatus(LeaveStatus.PENDING),
                employeeRepository.count()
        );
    }

    public DashboardDtos.ManagerDashboardResponse manager(Long employeeId) {
        return new DashboardDtos.ManagerDashboardResponse(
                List.of(
                        new DashboardDtos.DashboardMetric("Team Health", "Strong", "+4%"),
                        new DashboardDtos.DashboardMetric("Avg Rating", String.format("%.1f", performanceApplicationService.averageRating(employeeId)), "+0.3"),
                        new DashboardDtos.DashboardMetric("Leave Balance", String.valueOf(leaveApplicationService.leaveBalance(employeeId)), "steady")
                ),
                employeeRepository.count(),
                3
        );
    }

    public DashboardDtos.EmployeeDashboardResponse employee(Long employeeId) {
        var engagement = aiIntelligenceApplicationService.engagement(employeeId);
        return new DashboardDtos.EmployeeDashboardResponse(
                List.of(
                        new DashboardDtos.DashboardMetric("Performance", String.format("%.1f", performanceApplicationService.averageRating(employeeId)), "+0.2"),
                        new DashboardDtos.DashboardMetric("Engagement", String.format("%.0f", engagement.score()), "+3"),
                        new DashboardDtos.DashboardMetric("Leave Balance", String.valueOf(leaveApplicationService.leaveBalance(employeeId)), "steady")
                ),
                leaveApplicationService.leaveBalance(employeeId),
                engagement.score()
        );
    }
}
