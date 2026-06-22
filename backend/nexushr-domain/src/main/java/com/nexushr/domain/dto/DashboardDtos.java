package com.nexushr.domain.dto;

import java.math.BigDecimal;
import java.util.List;

public final class DashboardDtos {

    private DashboardDtos() {
    }

    public record DashboardMetric(String label, String value, String trend) {
    }

    public record AdminDashboardResponse(
            List<DashboardMetric> metrics,
            BigDecimal payrollThisMonth,
            long pendingApprovals,
            long totalEmployees
    ) {
    }

    public record ManagerDashboardResponse(
            List<DashboardMetric> metrics,
            long directReports,
            long pendingReviews
    ) {
    }

    public record EmployeeDashboardResponse(
            List<DashboardMetric> metrics,
            long remainingLeaveDays,
            Double engagementScore
    ) {
    }
}
