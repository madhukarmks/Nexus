package com.nexushr.domain.service;

import com.nexushr.common.exception.ResourceNotFoundException;
import com.nexushr.domain.dto.PerformanceDtos;
import com.nexushr.domain.model.Employee;
import com.nexushr.domain.model.PerformanceGoal;
import com.nexushr.domain.model.PerformanceReview;
import com.nexushr.domain.model.ReviewFeedback;
import com.nexushr.domain.repository.EmployeeRepository;
import com.nexushr.domain.repository.PerformanceGoalRepository;
import com.nexushr.domain.repository.PerformanceReviewRepository;
import com.nexushr.domain.repository.ReviewFeedbackRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PerformanceApplicationService {

    private final PerformanceGoalRepository performanceGoalRepository;
    private final PerformanceReviewRepository performanceReviewRepository;
    private final ReviewFeedbackRepository reviewFeedbackRepository;
    private final EmployeeRepository employeeRepository;

    public PerformanceApplicationService(PerformanceGoalRepository performanceGoalRepository,
                                         PerformanceReviewRepository performanceReviewRepository,
                                         ReviewFeedbackRepository reviewFeedbackRepository,
                                         EmployeeRepository employeeRepository) {
        this.performanceGoalRepository = performanceGoalRepository;
        this.performanceReviewRepository = performanceReviewRepository;
        this.reviewFeedbackRepository = reviewFeedbackRepository;
        this.employeeRepository = employeeRepository;
    }

    public List<PerformanceGoal> goals(Long employeeId) {
        return performanceGoalRepository.findByEmployeeId(employeeId);
    }

    public List<PerformanceReview> reviews(Long employeeId) {
        return performanceReviewRepository.findByEmployeeId(employeeId);
    }

    @Transactional
    public PerformanceGoal createGoal(PerformanceDtos.GoalRequest request) {
        Employee employee = employeeRepository.findById(request.employeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        PerformanceGoal goal = new PerformanceGoal();
        goal.setEmployee(employee);
        goal.setTitle(request.title());
        goal.setDescription(request.description());
        goal.setDueDate(request.dueDate());
        if (request.status() != null) {
            goal.setStatus(request.status());
        }
        return performanceGoalRepository.save(goal);
    }

    @Transactional
    public PerformanceReview createReview(PerformanceDtos.ReviewRequest request) {
        Employee employee = employeeRepository.findById(request.employeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        Employee reviewer = employeeRepository.findById(request.reviewerId())
                .orElseThrow(() -> new ResourceNotFoundException("Reviewer not found"));
        PerformanceReview review = new PerformanceReview();
        review.setEmployee(employee);
        review.setReviewer(reviewer);
        review.setRating(request.rating());
        review.setSummary(request.summary());
        review.setDevelopmentPlan(request.developmentPlan());
        if (request.status() != null) {
            review.setStatus(request.status());
        }
        return performanceReviewRepository.save(review);
    }

    @Transactional
    public ReviewFeedback addFeedback(Long reviewId, PerformanceDtos.FeedbackRequest request) {
        PerformanceReview review = performanceReviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found"));
        Employee author = employeeRepository.findById(request.authorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author not found"));
        ReviewFeedback feedback = new ReviewFeedback();
        feedback.setReview(review);
        feedback.setAuthor(author);
        feedback.setComments(request.comments());
        return reviewFeedbackRepository.save(feedback);
    }

    public double averageRating(Long employeeId) {
        return performanceReviewRepository.findByEmployeeId(employeeId).stream()
                .mapToInt(PerformanceReview::getRating)
                .average()
                .orElse(0.0);
    }
}

