package com.nexushr.app.controller;

import com.nexushr.app.support.PayslipPdfGenerator;
import com.nexushr.common.web.ApiResponse;
import com.nexushr.domain.dto.PayrollDtos;
import com.nexushr.domain.model.PayrollRecord;
import com.nexushr.domain.service.PayrollApplicationService;
import jakarta.validation.Valid;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/payroll")
public class PayrollController {

    private final PayrollApplicationService payrollApplicationService;
    private final PayslipPdfGenerator payslipPdfGenerator;

    public PayrollController(PayrollApplicationService payrollApplicationService,
                             PayslipPdfGenerator payslipPdfGenerator) {
        this.payrollApplicationService = payrollApplicationService;
        this.payslipPdfGenerator = payslipPdfGenerator;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ApiResponse<List<PayrollDtos.PayrollResponse>> list(@RequestParam Long employeeId) {
        return ApiResponse.success(payrollApplicationService.list(employeeId), "Payroll records fetched");
    }

    @PostMapping("/generate")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<PayrollDtos.PayrollResponse> generate(@Valid @RequestBody PayrollDtos.PayrollGenerationRequest request) {
        return ApiResponse.success(payrollApplicationService.generate(request), "Payroll generated");
    }

    @GetMapping("/{payrollId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ApiResponse<Map<String, Object>> get(@PathVariable Long payrollId) {
        PayrollRecord payroll = payrollApplicationService.findPayroll(payrollId);
        return ApiResponse.success(Map.of(
                "id", payroll.getId(),
                "employeeId", payroll.getEmployee().getId(),
                "payrollMonth", payroll.getPayrollMonth(),
                "grossPay", payroll.getGrossPay(),
                "taxDeduction", payroll.getTaxDeduction(),
                "netPay", payroll.getNetPay(),
                "status", payroll.getStatus()
        ), "Payroll record fetched");
    }

    @GetMapping("/{payrollId}/payslip")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ResponseEntity<byte[]> payslip(@PathVariable Long payrollId) {
        PayrollRecord payroll = payrollApplicationService.findPayroll(payrollId);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, ContentDisposition.inline()
                        .filename("payslip-" + payroll.getPayrollMonth() + ".pdf")
                        .build().toString())
                .body(payslipPdfGenerator.generate(payroll));
    }

    @GetMapping("/export")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<byte[]> export() {
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=payroll-report.csv")
                .body(payrollApplicationService.exportCsv().getBytes(StandardCharsets.UTF_8));
    }
}
