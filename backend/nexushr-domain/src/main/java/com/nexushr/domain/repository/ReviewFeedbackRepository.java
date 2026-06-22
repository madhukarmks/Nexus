package com.nexushr.domain.repository;

import com.nexushr.domain.model.ReviewFeedback;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewFeedbackRepository extends JpaRepository<ReviewFeedback, Long> {
    List<ReviewFeedback> findByReviewId(Long reviewId);
}

