package com.nexushr.domain.service;

import com.nexushr.common.exception.ResourceNotFoundException;
import com.nexushr.domain.dto.EmployeeDtos;
import com.nexushr.domain.model.ApprovalStatus;
import com.nexushr.domain.model.Department;
import com.nexushr.domain.model.Employee;
import com.nexushr.domain.model.EmployeeDocument;
import com.nexushr.domain.model.EmployeeWorkflow;
import com.nexushr.domain.model.EmploymentStatus;
import com.nexushr.domain.model.PlatformRole;
import com.nexushr.domain.model.WorkflowType;
import com.nexushr.domain.repository.DepartmentRepository;
import com.nexushr.domain.repository.EmployeeDocumentRepository;
import com.nexushr.domain.repository.EmployeeRepository;
import com.nexushr.domain.repository.EmployeeWorkflowRepository;
import com.nexushr.domain.repository.PlatformRoleRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeApplicationService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final PlatformRoleRepository platformRoleRepository;
    private final EmployeeDocumentRepository employeeDocumentRepository;
    private final EmployeeWorkflowRepository employeeWorkflowRepository;

    public EmployeeApplicationService(EmployeeRepository employeeRepository,
                                      DepartmentRepository departmentRepository,
                                      PlatformRoleRepository platformRoleRepository,
                                      EmployeeDocumentRepository employeeDocumentRepository,
                                      EmployeeWorkflowRepository employeeWorkflowRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.platformRoleRepository = platformRoleRepository;
        this.employeeDocumentRepository = employeeDocumentRepository;
        this.employeeWorkflowRepository = employeeWorkflowRepository;
    }

    public List<EmployeeDtos.EmployeeResponse> listEmployees() {
        return employeeRepository.findAll().stream().map(this::toResponse).toList();
    }

    public EmployeeDtos.EmployeeResponse getEmployee(Long employeeId) {
        return toResponse(findEmployee(employeeId));
    }

    @Transactional
    public EmployeeDtos.EmployeeResponse createEmployee(EmployeeDtos.EmployeeRequest request) {
        Department department = departmentRepository.findById(request.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
        PlatformRole role = platformRoleRepository.findById(request.roleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));

        Employee employee = new Employee();
        applyEmployee(employee, request, department, role);
        employee.setStatus(EmploymentStatus.ONBOARDING);
        employee = employeeRepository.save(employee);

        createWorkflow(employee, WorkflowType.ONBOARDING);
        return toResponse(employee);
    }

    @Transactional
    public EmployeeDtos.EmployeeResponse updateEmployee(Long employeeId, EmployeeDtos.EmployeeRequest request) {
        Employee employee = findEmployee(employeeId);
        Department department = departmentRepository.findById(request.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
        PlatformRole role = platformRoleRepository.findById(request.roleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));
        applyEmployee(employee, request, department, role);
        return toResponse(employeeRepository.save(employee));
    }

    @Transactional
    public EmployeeDocument uploadDocument(Long employeeId, EmployeeDtos.DocumentRequest request) {
        Employee employee = findEmployee(employeeId);
        EmployeeDocument document = new EmployeeDocument();
        document.setEmployee(employee);
        document.setDocumentType(request.documentType());
        document.setDocumentName(request.documentName());
        document.setDocumentPath(request.documentPath());
        return employeeDocumentRepository.save(document);
    }

    @Transactional
    public EmployeeDtos.EmployeeResponse startOnboarding(Long employeeId) {
        Employee employee = findEmployee(employeeId);
        employee.setStatus(EmploymentStatus.ONBOARDING);
        employeeRepository.save(employee);
        createWorkflow(employee, WorkflowType.ONBOARDING);
        return toResponse(employee);
    }

    @Transactional
    public EmployeeDtos.EmployeeResponse startOffboarding(Long employeeId) {
        Employee employee = findEmployee(employeeId);
        employee.setStatus(EmploymentStatus.OFFBOARDING);
        employee.setExitDate(LocalDate.now().plusDays(14));
        employeeRepository.save(employee);
        createWorkflow(employee, WorkflowType.OFFBOARDING);
        return toResponse(employee);
    }

    @Transactional
    public EmployeeWorkflow approveLatestWorkflow(Long employeeId, EmployeeDtos.WorkflowApprovalRequest request) {
        Employee employee = findEmployee(employeeId);
        EmployeeWorkflow workflow = employeeWorkflowRepository.findByEmployeeId(employeeId).stream()
                .reduce((first, second) -> second)
                .orElseThrow(() -> new ResourceNotFoundException("Workflow not found"));
        workflow.setApprovalComment(request.comment());
        workflow.setStatus(request.approved() ? ApprovalStatus.APPROVED : ApprovalStatus.REJECTED);
        if (workflow.getWorkflowType() == WorkflowType.ONBOARDING && request.approved()) {
            employee.setStatus(EmploymentStatus.ACTIVE);
        }
        if (workflow.getWorkflowType() == WorkflowType.OFFBOARDING && request.approved()) {
            employee.setStatus(EmploymentStatus.INACTIVE);
            employee.setExitDate(LocalDate.now());
        }
        employeeRepository.save(employee);
        return employeeWorkflowRepository.save(workflow);
    }

    private void applyEmployee(Employee employee, EmployeeDtos.EmployeeRequest request, Department department, PlatformRole role) {
        employee.setEmployeeCode(request.employeeCode());
        employee.setFirstName(request.firstName());
        employee.setLastName(request.lastName());
        employee.setEmail(request.email());
        employee.setPhoneNumber(request.phoneNumber());
        employee.setDesignation(request.designation());
        employee.setBaseSalary(request.baseSalary());
        employee.setDateOfJoining(request.dateOfJoining());
        employee.setDepartment(department);
        employee.setRole(role);
        employee.setSkills(request.skills());
    }

    private void createWorkflow(Employee employee, WorkflowType workflowType) {
        EmployeeWorkflow workflow = new EmployeeWorkflow();
        workflow.setEmployee(employee);
        workflow.setWorkflowType(workflowType);
        employeeWorkflowRepository.save(workflow);
    }

    private Employee findEmployee(Long employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    }

    private EmployeeDtos.EmployeeResponse toResponse(Employee employee) {
        return new EmployeeDtos.EmployeeResponse(
                employee.getId(),
                employee.getEmployeeCode(),
                employee.getFirstName() + " " + employee.getLastName(),
                employee.getEmail(),
                employee.getDesignation(),
                employee.getDepartment().getName(),
                employee.getRole().getName().name(),
                employee.getStatus(),
                employee.getBaseSalary(),
                employee.getSkills()
        );
    }
}
