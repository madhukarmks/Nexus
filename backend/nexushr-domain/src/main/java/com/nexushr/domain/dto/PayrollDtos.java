package com.nexushr.domain.dto;

import com.nexushr.domain.model.PayrollStatus;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.YearMonth;

public final class PayrollDtos {

    private PayrollDtos() {
    }

    public record PayrollGenerationRequest(
            @NotNull Long employeeId,
            @NotNull YearMonth payrollMonth,
            BigDecimal taxRateOverride
    ) {
    }

    public record PayrollResponse(
            Long id,
            Long employeeId,
            YearMonth payrollMonth,
            BigDecimal grossPay,
            BigDecimal taxDeduction,
            BigDecimal netPay,
            PayrollStatus status
    ) {
    }
}

