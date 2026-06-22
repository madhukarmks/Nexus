package com.nexushr.app.controller;

import com.nexushr.common.web.ApiResponse;
import com.nexushr.domain.dto.AiDtos;
import com.nexushr.domain.service.AiIntelligenceApplicationService;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/ai")
public class AiController {

    private final AiIntelligenceApplicationService aiIntelligenceApplicationService;

    public AiController(AiIntelligenceApplicationService aiIntelligenceApplicationService) {
        this.aiIntelligenceApplicationService = aiIntelligenceApplicationService;
    }

    @GetMapping("/attrition-risk/{employeeId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<AiDtos.AttritionRiskResponse> attritionRisk(@PathVariable Long employeeId) {
        return ApiResponse.success(aiIntelligenceApplicationService.attritionRisk(employeeId), "Attrition risk calculated");
    }

    @GetMapping("/engagement-score/{employeeId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ApiResponse<AiDtos.EngagementResponse> engagement(@PathVariable Long employeeId) {
        return ApiResponse.success(aiIntelligenceApplicationService.engagement(employeeId), "Engagement score calculated");
    }

    @GetMapping("/skill-gap/{employeeId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<AiDtos.SkillGapResponse> skillGap(@PathVariable Long employeeId) {
        return ApiResponse.success(aiIntelligenceApplicationService.skillGap(employeeId), "Skill gap analysis generated");
    }

    @PostMapping("/workforce-plan")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<AiDtos.WorkforcePlanResponse> workforcePlan(@Valid @RequestBody AiDtos.WorkforcePlanRequest request) {
        return ApiResponse.success(aiIntelligenceApplicationService.workforcePlan(request), "Workforce plan generated");
    }

    @GetMapping("/dashboard")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<Map<String, String>> dashboard() {
        return ApiResponse.success(Map.of("status", "active", "models", "OpenAI,Hugging Face"), "AI dashboard fetched");
    }
}

