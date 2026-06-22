package com.nexushr.domain.service;

import com.nexushr.common.exception.ResourceNotFoundException;
import com.nexushr.domain.dto.PayrollDtos;
import com.nexushr.domain.model.Employee;
import com.nexushr.domain.model.PayrollRecord;
import com.nexushr.domain.model.PayrollStatus;
import com.nexushr.domain.repository.EmployeeRepository;
import com.nexushr.domain.repository.PayrollRecordRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.YearMonth;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PayrollApplicationService {

    private static final BigDecimal DEFAULT_TAX_RATE = new BigDecimal("0.18");

    private final PayrollRecordRepository payrollRecordRepository;
    private final EmployeeRepository employeeRepository;

    public PayrollApplicationService(PayrollRecordRepository payrollRecordRepository, EmployeeRepository employeeRepository) {
        this.payrollRecordRepository = payrollRecordRepository;
        this.employeeRepository = employeeRepository;
    }

    public List<PayrollDtos.PayrollResponse> list(Long employeeId) {
        return payrollRecordRepository.findByEmployeeId(employeeId).stream().map(this::toResponse).toList();
    }

    public PayrollRecord findPayroll(Long payrollId) {
        return payrollRecordRepository.findById(payrollId)
                .orElseThrow(() -> new ResourceNotFoundException("Payroll record not found"));
    }

    @Transactional
    public PayrollDtos.PayrollResponse generate(PayrollDtos.PayrollGenerationRequest request) {
        Employee employee = employeeRepository.findById(request.employeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        YearMonth month = request.payrollMonth();
        PayrollRecord payroll = payrollRecordRepository.findByEmployeeIdAndPayrollMonth(employee.getId(), month)
                .orElseGet(PayrollRecord::new);

        BigDecimal taxRate = request.taxRateOverride() == null ? DEFAULT_TAX_RATE : request.taxRateOverride();
        BigDecimal gross = employee.getBaseSalary();
        BigDecimal tax = gross.multiply(taxRate).setScale(2, RoundingMode.HALF_UP);
        BigDecimal net = gross.subtract(tax);

        payroll.setEmployee(employee);
        payroll.setPayrollMonth(month);
        payroll.setGrossPay(gross);
        payroll.setTaxDeduction(tax);
        payroll.setNetPay(net);
        payroll.setStatus(PayrollStatus.PROCESSED);

        return toResponse(payrollRecordRepository.save(payroll));
    }

    public String exportCsv() {
        StringBuilder builder = new StringBuilder("employeeId,payrollMonth,grossPay,taxDeduction,netPay,status\n");
        payrollRecordRepository.findAll().forEach(record -> builder.append(record.getEmployee().getId()).append(",")
                .append(record.getPayrollMonth()).append(",")
                .append(record.getGrossPay()).append(",")
                .append(record.getTaxDeduction()).append(",")
                .append(record.getNetPay()).append(",")
                .append(record.getStatus()).append("\n"));
        return builder.toString();
    }

    private PayrollDtos.PayrollResponse toResponse(PayrollRecord payroll) {
        return new PayrollDtos.PayrollResponse(
                payroll.getId(),
                payroll.getEmployee().getId(),
                payroll.getPayrollMonth(),
                payroll.getGrossPay(),
                payroll.getTaxDeduction(),
                payroll.getNetPay(),
                payroll.getStatus()
        );
    }
}

