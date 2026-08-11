package com.employeeleavehub.employeeleavehub.service;

import com.employeeleavehub.employeeleavehub.entity.Department;
import java.util.List;

public interface DepartmentService {
    Department createDepartment(Department department);
    List<Department> getAllDepartments();
    Department getDepartmentById(Integer departmentId);
    Department updateDepartment(Integer departmentId, Department department);
    void deleteDepartment(Integer departmentId);
}