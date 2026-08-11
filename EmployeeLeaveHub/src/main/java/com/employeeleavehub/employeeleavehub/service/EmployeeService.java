package com.employeeleavehub.employeeleavehub.service;

import com.employeeleavehub.employeeleavehub.entity.Employee;
import com.employeeleavehub.employeeleavehub.dto.EmployeeResponseDto;
import java.util.List;

public interface EmployeeService {
    Employee createEmployee(Employee employee);
    List<EmployeeResponseDto> getAllEmployees();
    EmployeeResponseDto getEmployeeById(Integer employeeId);
    Employee updateEmployee(Integer employeeId, Employee employee);
    void deleteEmployee(Integer employeeId);
}