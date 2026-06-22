package com.nexushr.domain.service;

import com.nexushr.common.exception.ResourceNotFoundException;
import com.nexushr.domain.dto.AiDtos;
import com.nexushr.domain.model.AttendanceStatus;
import com.nexushr.domain.model.Employee;
import com.nexushr.domain.model.EngagementScore;
import com.nexushr.domain.model.SkillAnalysis;
import com.nexushr.domain.repository.AttendanceRecordRepository;
import com.nexushr.domain.repository.EmployeeRepository;
import com.nexushr.domain.repository.EngagementScoreRepository;
import com.nexushr.domain.repository.PerformanceReviewRepository;
import com.nexushr.domain.repository.SkillAnalysisRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AiIntelligenceApplicationService {

    private final EmployeeRepository employeeRepository;
    private final AttendanceRecordRepository attendanceRecordRepository;
    private final PerformanceReviewRepository performanceReviewRepository;
    private final SkillAnalysisRepository skillAnalysisRepository;
    private final EngagementScoreRepository engagementScoreRepository;

    public AiIntelligenceApplicationService(EmployeeRepository employeeRepository,
                                            AttendanceRecordRepository attendanceRecordRepository,
                                            PerformanceReviewRepository performanceReviewRepository,
                                            SkillAnalysisRepository skillAnalysisRepository,
                                            EngagementScoreRepository engagementScoreRepository) {
        this.employeeRepository = employeeRepository;
        this.attendanceRecordRepository = attendanceRecordRepository;
        this.performanceReviewRepository = performanceReviewRepository;
        this.skillAnalysisRepository = skillAnalysisRepository;
        this.engagementScoreRepository = engagementScoreRepository;
    }

    public AiDtos.AttritionRiskResponse attritionRisk(Long employeeId) {
        Employee employee = findEmployee(employeeId);
        double rating = performanceReviewRepository.findByEmployeeId(employeeId).stream()
                .mapToInt(review -> review.getRating())
                .average()
                .orElse(3.0);
        long lateCount = attendanceRecordRepository.findByEmployeeId(employeeId).stream()
                .filter(record -> record.getStatus() == AttendanceStatus.LATE)
                .count();
        double engagement = engagement(employeeId).score();

        double risk = Math.min(0.95, ((lateCount * 0.05) + ((5 - rating) * 0.12) + ((100 - engagement) / 180)));
        List<String> drivers = new ArrayList<>();
        if (lateCount > 3) {
            drivers.add("Attendance volatility detected");
        }
        if (rating < 3.0) {
            drivers.add("Recent performance trend is below benchmark");
        }
        if (engagement < 65) {
            drivers.add("Engagement score indicates elevated churn risk");
        }
        if (drivers.isEmpty()) {
            drivers.add("Workforce signals currently stable");
        }

        return new AiDtos.AttritionRiskResponse(employee.getId(), risk, drivers);
    }

    @Transactional
    public AiDtos.SkillGapResponse skillGap(Long employeeId) {
        Employee employee = findEmployee(employeeId);
        String requiredSkills = employee.getDesignation() == null ? "communication, ownership, analytics" : employee.getDesignation().toLowerCase().contains("engineer")
                ? "java, spring, cloud, sql"
                : "leadership, planning, communication, analytics";
        String currentSkills = employee.getSkills() == null ? "" : employee.getSkills();
        List<String> missing = List.of(requiredSkills.split(",")).stream()
                .map(String::trim)
                .filter(skill -> !currentSkills.toLowerCase().contains(skill))
                .toList();
        double matchScore = Math.max(20, 100 - (missing.size() * 20));

        SkillAnalysis analysis = new SkillAnalysis();
        analysis.setEmployee(employee);
        analysis.setCurrentSkills(currentSkills);
        analysis.setRequiredSkills(requiredSkills);
        analysis.setGaps(String.join(", ", missing));
        analysis.setMatchScore(matchScore);
        skillAnalysisRepository.save(analysis);

        return new AiDtos.SkillGapResponse(employeeId, matchScore, analysis.getGaps(), "Upskill plan: " + String.join(", ", missing));
    }

    @Transactional
    public AiDtos.EngagementResponse engagement(Long employeeId) {
        Employee employee = findEmployee(employeeId);
        double rating = performanceReviewRepository.findByEmployeeId(employeeId).stream()
                .mapToInt(review -> review.getRating())
                .average()
                .orElse(3.5);
        long presentDays = attendanceRecordRepository.findByEmployeeId(employeeId).stream()
                .filter(record -> record.getStatus() == AttendanceStatus.PRESENT)
                .count();

        double score = Math.min(98, Math.max(35, (rating * 18) + (presentDays * 1.3)));
        String signals = "rating=" + rating + ", presentDays=" + presentDays;

        EngagementScore engagementScore = new EngagementScore();
        engagementScore.setEmployee(employee);
        engagementScore.setScore(score);
        engagementScore.setSignals(signals);
        engagementScoreRepository.save(engagementScore);

        return new AiDtos.EngagementResponse(employeeId, score, signals);
    }

    public AiDtos.WorkforcePlanResponse workforcePlan(AiDtos.WorkforcePlanRequest request) {
        int horizon = request.planningHorizonMonths() == null ? 6 : request.planningHorizonMonths();
        return new AiDtos.WorkforcePlanResponse(
                "Workforce plan generated for " + horizon + " months based on internal HR signals.",
                List.of(
                        "Backfill high-risk roles before quarter close",
                        "Target learning plans for low match-score employees",
                        "Increase manager check-ins for low engagement cohorts"
                )
        );
    }

    private Employee findEmployee(Long employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    }
}

