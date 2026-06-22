package com.nexushr.app.controller;

import com.nexushr.common.web.ApiResponse;
import com.nexushr.domain.dto.EmployeeDtos;
import com.nexushr.domain.model.EmployeeDocument;
import com.nexushr.domain.model.EmployeeWorkflow;
import com.nexushr.domain.service.EmployeeApplicationService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeApplicationService employeeApplicationService;

    public EmployeeController(EmployeeApplicationService employeeApplicationService) {
        this.employeeApplicationService = employeeApplicationService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<List<EmployeeDtos.EmployeeResponse>> list() {
        return ApiResponse.success(employeeApplicationService.listEmployees(), "Employees fetched");
    }

    @GetMapping("/{employeeId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ApiResponse<EmployeeDtos.EmployeeResponse> get(@PathVariable Long employeeId) {
        return ApiResponse.success(employeeApplicationService.getEmployee(employeeId), "Employee fetched");
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<EmployeeDtos.EmployeeResponse> create(@Valid @RequestBody EmployeeDtos.EmployeeRequest request) {
        return ApiResponse.success(employeeApplicationService.createEmployee(request), "Employee created");
    }

    @PutMapping("/{employeeId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<EmployeeDtos.EmployeeResponse> update(@PathVariable Long employeeId,
                                                             @Valid @RequestBody EmployeeDtos.EmployeeRequest request) {
        return ApiResponse.success(employeeApplicationService.updateEmployee(employeeId, request), "Employee updated");
    }

    @PostMapping("/{employeeId}/documents")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<Map<String, Object>> uploadDocument(@PathVariable Long employeeId,
                                                           @Valid @RequestBody EmployeeDtos.DocumentRequest request) {
        EmployeeDocument document = employeeApplicationService.uploadDocument(employeeId, request);
        return ApiResponse.success(Map.of(
                "id", document.getId(),
                "documentType", document.getDocumentType(),
                "documentName", document.getDocumentName(),
                "documentPath", document.getDocumentPath()
        ), "Document linked");
    }

    @PostMapping("/{employeeId}/onboard")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<EmployeeDtos.EmployeeResponse> onboard(@PathVariable Long employeeId) {
        return ApiResponse.success(employeeApplicationService.startOnboarding(employeeId), "Onboarding started");
    }

    @PostMapping("/{employeeId}/offboard")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<EmployeeDtos.EmployeeResponse> offboard(@PathVariable Long employeeId) {
        return ApiResponse.success(employeeApplicationService.startOffboarding(employeeId), "Offboarding started");
    }

    @PostMapping("/{employeeId}/approve")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<Map<String, Object>> approveWorkflow(@PathVariable Long employeeId,
                                                            @RequestBody EmployeeDtos.WorkflowApprovalRequest request) {
        EmployeeWorkflow workflow = employeeApplicationService.approveLatestWorkflow(employeeId, request);
        return ApiResponse.success(Map.of(
                "id", workflow.getId(),
                "workflowType", workflow.getWorkflowType(),
                "status", workflow.getStatus(),
                "approvalComment", workflow.getApprovalComment()
        ), "Workflow updated");
    }
}
