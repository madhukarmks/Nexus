package com.nexushr.domain.dto;

import java.util.List;

public final class AiDtos {

    private AiDtos() {
    }

    public record AttritionRiskResponse(
            Long employeeId,
            double riskScore,
            List<String> drivers
    ) {
    }

    public record SkillGapResponse(
            Long employeeId,
            double matchScore,
            String gaps,
            String recommendation
    ) {
    }

    public record EngagementResponse(
            Long employeeId,
            double score,
            String signals
    ) {
    }

    public record WorkforcePlanRequest(String prompt, Integer planningHorizonMonths) {
    }

    public record WorkforcePlanResponse(String summary, List<String> actions) {
    }
}

