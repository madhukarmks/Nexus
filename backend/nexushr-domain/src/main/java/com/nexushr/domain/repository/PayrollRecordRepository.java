package com.nexushr.domain.repository;

import com.nexushr.domain.model.PayrollRecord;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PayrollRecordRepository extends JpaRepository<PayrollRecord, Long> {
    List<PayrollRecord> findByEmployeeId(Long employeeId);

    Optional<PayrollRecord> findByEmployeeIdAndPayrollMonth(Long employeeId, YearMonth payrollMonth);
}

