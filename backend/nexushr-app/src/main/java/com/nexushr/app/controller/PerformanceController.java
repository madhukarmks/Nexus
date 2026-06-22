package com.nexushr.app.controller;

import com.nexushr.common.web.ApiResponse;
import com.nexushr.domain.dto.PerformanceDtos;
import com.nexushr.domain.model.PerformanceGoal;
import com.nexushr.domain.model.PerformanceReview;
import com.nexushr.domain.model.ReviewFeedback;
import com.nexushr.domain.service.PerformanceApplicationService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class PerformanceController {

    private final PerformanceApplicationService performanceApplicationService;

    public PerformanceController(PerformanceApplicationService performanceApplicationService) {
        this.performanceApplicationService = performanceApplicationService;
    }

    @GetMapping("/goals")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ApiResponse<List<Map<String, Object>>> goals(@RequestParam Long employeeId) {
        List<Map<String, Object>> items = performanceApplicationService.goals(employeeId).stream()
                .map(goal -> Map.<String, Object>of(
                        "id", goal.getId(),
                        "title", goal.getTitle(),
                        "description", goal.getDescription(),
                        "dueDate", goal.getDueDate(),
                        "status", goal.getStatus()
                ))
                .toList();
        return ApiResponse.success(items, "Goals fetched");
    }

    @PostMapping("/goals")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<Map<String, Object>> createGoal(@Valid @RequestBody PerformanceDtos.GoalRequest request) {
        PerformanceGoal goal = performanceApplicationService.createGoal(request);
        return ApiResponse.success(Map.of(
                "id", goal.getId(),
                "title", goal.getTitle(),
                "status", goal.getStatus()
        ), "Goal created");
    }

    @GetMapping("/reviews")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ApiResponse<List<Map<String, Object>>> reviews(@RequestParam Long employeeId) {
        List<Map<String, Object>> items = performanceApplicationService.reviews(employeeId).stream()
                .map(review -> Map.<String, Object>of(
                        "id", review.getId(),
                        "summary", review.getSummary(),
                        "rating", review.getRating(),
                        "status", review.getStatus()
                ))
                .toList();
        return ApiResponse.success(items, "Reviews fetched");
    }

    @PostMapping("/reviews")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<Map<String, Object>> createReview(@Valid @RequestBody PerformanceDtos.ReviewRequest request) {
        PerformanceReview review = performanceApplicationService.createReview(request);
        return ApiResponse.success(Map.of(
                "id", review.getId(),
                "rating", review.getRating(),
                "status", review.getStatus()
        ), "Review created");
    }

    @PostMapping("/reviews/{reviewId}/feedback")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ApiResponse<Map<String, Object>> addFeedback(@PathVariable Long reviewId,
                                                        @Valid @RequestBody PerformanceDtos.FeedbackRequest request) {
        ReviewFeedback feedback = performanceApplicationService.addFeedback(reviewId, request);
        return ApiResponse.success(Map.of(
                "id", feedback.getId(),
                "comments", feedback.getComments()
        ), "Feedback added");
    }

    @GetMapping("/performance/analytics")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<Map<String, Double>> analytics(@RequestParam Long employeeId) {
        return ApiResponse.success(Map.of("averageRating", performanceApplicationService.averageRating(employeeId)), "Performance analytics fetched");
    }
}
