package com.nexushr.domain.dto;

import com.nexushr.domain.model.DocumentType;
import com.nexushr.domain.model.EmploymentStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public final class EmployeeDtos {

    private EmployeeDtos() {
    }

    public record EmployeeRequest(
            @NotBlank String employeeCode,
            @NotBlank String firstName,
            @NotBlank String lastName,
            @NotBlank @Email String email,
            String phoneNumber,
            String designation,
            @NotNull BigDecimal baseSalary,
            @NotNull LocalDate dateOfJoining,
            @NotNull Long departmentId,
            @NotNull Long roleId,
            String skills
    ) {
    }

    public record EmployeeResponse(
            Long id,
            String employeeCode,
            String fullName,
            String email,
            String designation,
            String department,
            String role,
            EmploymentStatus status,
            BigDecimal baseSalary,
            String skills
    ) {
    }

    public record DocumentRequest(
            @NotNull DocumentType documentType,
            @NotBlank String documentName,
            @NotBlank String documentPath
    ) {
    }

    public record WorkflowApprovalRequest(String comment, boolean approved) {
    }
}

