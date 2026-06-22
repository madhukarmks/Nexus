package com.nexushr.domain.dto;

import com.nexushr.domain.model.GoalStatus;
import com.nexushr.domain.model.ReviewStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public final class PerformanceDtos {

    private PerformanceDtos() {
    }

    public record GoalRequest(
            @NotNull Long employeeId,
            @NotBlank String title,
            @NotBlank String description,
            @NotNull LocalDate dueDate,
            GoalStatus status
    ) {
    }

    public record ReviewRequest(
            @NotNull Long employeeId,
            @NotNull Long reviewerId,
            @NotNull @Min(1) @Max(5) Integer rating,
            @NotBlank String summary,
            String developmentPlan,
            ReviewStatus status
    ) {
    }

    public record FeedbackRequest(
            @NotNull Long authorId,
            @NotBlank String comments
    ) {
    }
}

