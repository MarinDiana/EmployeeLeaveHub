package com.employeeleavehub.employeeleavehub.controller;
import com.employeeleavehub.employeeleavehub.entity.Employee;
import com.employeeleavehub.employeeleavehub.dto.EmployeeResponseDto;
import com.employeeleavehub.employeeleavehub.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;
    @PostMapping
    public Employee createEmployee(
            @RequestBody Employee employee) {
        return employeeService.createEmployee(employee);
    }

    @GetMapping
    public List<EmployeeResponseDto> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{employeeId}")
    public EmployeeResponseDto getEmployeeById(
            @PathVariable Integer employeeId) {
        return employeeService.getEmployeeById(employeeId);
    }

    @PutMapping("/{employeeId}")
    public Employee updateEmployee(
            @PathVariable Integer employeeId,
            @RequestBody Employee employee) {
        return employeeService.updateEmployee(
                employeeId,
                employee
        );
    }

    @DeleteMapping("/{employeeId}")
    public void deleteEmployee(
            @PathVariable Integer employeeId) {
        employeeService.deleteEmployee(employeeId);
    }
}