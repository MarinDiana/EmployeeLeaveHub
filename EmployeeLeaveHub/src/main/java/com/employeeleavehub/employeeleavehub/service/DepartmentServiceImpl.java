package com.employeeleavehub.employeeleavehub.service;

import com.employeeleavehub.employeeleavehub.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.employeeleavehub.employeeleavehub.entity.Department;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    @Override
    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }
    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }
    @Override
    public Department getDepartmentById(Integer departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }
    @Override
    public Department updateDepartment(Integer departmentId, Department department) {
        Department existingDepartment = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        existingDepartment.setDepartmentName(department.getDepartmentName());
        existingDepartment.setManager(department.getManager());
        existingDepartment.setMaxAbsentEmployees(department.getMaxAbsentEmployees());
        return departmentRepository.save(existingDepartment);
    }
    @Override
    public void deleteDepartment(Integer departmentId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        departmentRepository.delete(department);
    }
}