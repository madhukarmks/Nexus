package com.nexushr.domain.dto;

import com.nexushr.domain.model.LeaveStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public final class LeaveDtos {

    private LeaveDtos() {
    }

    public record LeaveRequestCommand(
            @NotNull Long employeeId,
            @NotNull @FutureOrPresent LocalDate startDate,
            @NotNull @FutureOrPresent LocalDate endDate,
            @NotBlank String leaveType,
            @NotBlank String reason
    ) {
    }

    public record LeaveResponse(
            Long id,
            Long employeeId,
            LocalDate startDate,
            LocalDate endDate,
            String leaveType,
            LeaveStatus status
    ) {
    }
}

