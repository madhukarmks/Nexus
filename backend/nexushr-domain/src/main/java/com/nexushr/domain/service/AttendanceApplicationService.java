package com.nexushr.domain.service;

import com.nexushr.common.exception.BusinessException;
import com.nexushr.common.exception.ResourceNotFoundException;
import com.nexushr.domain.dto.AttendanceDtos;
import com.nexushr.domain.model.AttendanceRecord;
import com.nexushr.domain.model.AttendanceStatus;
import com.nexushr.domain.model.Employee;
import com.nexushr.domain.repository.AttendanceRecordRepository;
import com.nexushr.domain.repository.EmployeeRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AttendanceApplicationService {

    private final AttendanceRecordRepository attendanceRecordRepository;
    private final EmployeeRepository employeeRepository;

    public AttendanceApplicationService(AttendanceRecordRepository attendanceRecordRepository,
                                        EmployeeRepository employeeRepository) {
        this.attendanceRecordRepository = attendanceRecordRepository;
        this.employeeRepository = employeeRepository;
    }

    public List<AttendanceDtos.AttendanceResponse> findByEmployee(Long employeeId) {
        return attendanceRecordRepository.findByEmployeeId(employeeId).stream().map(this::toResponse).toList();
    }

    @Transactional
    public AttendanceDtos.AttendanceResponse checkIn(Long employeeId) {
        Employee employee = findEmployee(employeeId);
        AttendanceRecord attendance = attendanceRecordRepository.findByEmployeeIdAndWorkDate(employeeId, LocalDate.now())
                .orElseGet(() -> newRecord(employee));
        attendance.setCheckInTime(LocalDateTime.now());
        attendance.setStatus(LocalDateTime.now().getHour() > 9 ? AttendanceStatus.LATE : AttendanceStatus.PRESENT);
        return toResponse(attendanceRecordRepository.save(attendance));
    }

    @Transactional
    public AttendanceDtos.AttendanceResponse checkOut(Long employeeId) {
        AttendanceRecord attendance = attendanceRecordRepository.findByEmployeeIdAndWorkDate(employeeId, LocalDate.now())
                .orElseThrow(() -> new BusinessException("Check-in record not found"));
        attendance.setCheckOutTime(LocalDateTime.now());
        return toResponse(attendanceRecordRepository.save(attendance));
    }

    @Transactional
    public AttendanceDtos.AttendanceResponse biometricSync(Long employeeId) {
        AttendanceRecord attendance = attendanceRecordRepository.findByEmployeeIdAndWorkDate(employeeId, LocalDate.now())
                .orElseGet(() -> newRecord(findEmployee(employeeId)));
        attendance.setBiometricSynced(true);
        if (attendance.getCheckInTime() == null) {
            attendance.setCheckInTime(LocalDateTime.now().withHour(9).withMinute(0));
            attendance.setStatus(AttendanceStatus.PRESENT);
        }
        return toResponse(attendanceRecordRepository.save(attendance));
    }

    public AttendanceDtos.AttendanceAnalytics analytics() {
        long present = attendanceRecordRepository.countByStatus(AttendanceStatus.PRESENT);
        long absent = attendanceRecordRepository.countByStatus(AttendanceStatus.ABSENT);
        long late = attendanceRecordRepository.countByStatus(AttendanceStatus.LATE);
        long tracked = Math.max(1, present + absent + late);
        double onTimePercentage = (present * 100.0) / tracked;
        return new AttendanceDtos.AttendanceAnalytics(present, absent, late, onTimePercentage);
    }

    private Employee findEmployee(Long employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    }

    private AttendanceRecord newRecord(Employee employee) {
        AttendanceRecord attendance = new AttendanceRecord();
        attendance.setEmployee(employee);
        attendance.setWorkDate(LocalDate.now());
        attendance.setStatus(AttendanceStatus.PRESENT);
        attendance.setBiometricSynced(false);
        return attendance;
    }

    private AttendanceDtos.AttendanceResponse toResponse(AttendanceRecord record) {
        return new AttendanceDtos.AttendanceResponse(
                record.getId(),
                record.getEmployee().getId(),
                record.getWorkDate(),
                record.getCheckInTime(),
                record.getCheckOutTime(),
                record.getStatus(),
                record.isBiometricSynced()
        );
    }
}

