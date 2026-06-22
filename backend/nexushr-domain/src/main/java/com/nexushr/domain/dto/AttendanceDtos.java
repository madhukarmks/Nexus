package com.nexushr.domain.dto;

import com.nexushr.domain.model.AttendanceStatus;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;

public final class AttendanceDtos {

    private AttendanceDtos() {
    }

    public record AttendanceActionRequest(@NotNull Long employeeId) {
    }

    public record AttendanceResponse(
            Long id,
            Long employeeId,
            LocalDate workDate,
            LocalDateTime checkInTime,
            LocalDateTime checkOutTime,
            AttendanceStatus status,
            boolean biometricSynced
    ) {
    }

    public record AttendanceAnalytics(
            long presentCount,
            long absentCount,
            long lateCount,
            double onTimePercentage
    ) {
    }
}

