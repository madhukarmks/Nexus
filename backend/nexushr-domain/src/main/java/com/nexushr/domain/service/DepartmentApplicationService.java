package com.nexushr.domain.service;

import com.nexushr.common.exception.BusinessException;
import com.nexushr.domain.model.Department;
import com.nexushr.domain.repository.DepartmentRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartmentApplicationService {

    private final DepartmentRepository departmentRepository;

    public DepartmentApplicationService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<Department> list() {
        return departmentRepository.findAll();
    }

    @Transactional
    public Department create(Department department) {
        departmentRepository.findByName(department.getName()).ifPresent(existing -> {
            throw new BusinessException("Department already exists");
        });
        return departmentRepository.save(department);
    }
}

