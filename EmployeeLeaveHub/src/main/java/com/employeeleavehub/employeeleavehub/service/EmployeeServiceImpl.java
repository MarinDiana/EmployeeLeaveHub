package com.employeeleavehub.employeeleavehub.service;

import com.employeeleavehub.employeeleavehub.dto.EmployeeResponseDto;
import com.employeeleavehub.employeeleavehub.entity.Department;
import com.employeeleavehub.employeeleavehub.entity.Employee;
import com.employeeleavehub.employeeleavehub.repository.DepartmentRepository;
import com.employeeleavehub.employeeleavehub.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public Employee createEmployee(Employee employee) {
        Department department = departmentRepository
                .findById(employee.getDepartment().getDeptId())
                .orElseThrow(() ->
                        new RuntimeException("Department not found")
                );
        employee.setDepartment(department);
        return employeeRepository.save(employee);
    }

    @Override
    public List<EmployeeResponseDto> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public EmployeeResponseDto getEmployeeById(Integer employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found")
                );
        return mapToDto(employee);
    }

    @Override
    public Employee updateEmployee(Integer employeeId, Employee employee) {
        Employee existingEmployee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found")
                );
        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setRole(employee.getRole());
        existingEmployee.setAnnualLeaveDays(employee.getAnnualLeaveDays());
        existingEmployee.setAvailableLeaveDays(employee.getAvailableLeaveDays());
        if(employee.getDepartment() != null) {
            Department department = departmentRepository
                    .findById(employee.getDepartment().getDeptId())
                    .orElseThrow(() ->
                            new RuntimeException("Department not found")
                    );
            existingEmployee.setDepartment(department);
        }
        return employeeRepository.save(existingEmployee);
    }

    @Override
    public void deleteEmployee(Integer employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found")
                );
        employeeRepository.delete(employee);
    }

    private EmployeeResponseDto mapToDto(Employee employee) {
        EmployeeResponseDto dto = new EmployeeResponseDto();
        dto.setEmplId(employee.getEmplId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setRole(employee.getRole());
        if(employee.getDepartment() != null) {
            dto.setDepartmentName(
                    employee.getDepartment().getDepartmentName()
            );
        }
        dto.setAnnualLeaveDays(
                employee.getAnnualLeaveDays()
        );
        dto.setAvailableLeaveDays(
                employee.getAvailableLeaveDays()
        );
        return dto;
    }
}