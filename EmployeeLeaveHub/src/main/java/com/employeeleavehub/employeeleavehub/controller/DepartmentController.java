package com.employeeleavehub.employeeleavehub.controller;
import com.employeeleavehub.employeeleavehub.entity.Department;
import com.employeeleavehub.employeeleavehub.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;
    @PostMapping
    public Department createDepartment(@RequestBody Department department) {
        return departmentService.createDepartment(department);
    }
    @GetMapping
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }
    @GetMapping("/{departmentId}")
    public Department getDepartmentById(@PathVariable Integer departmentId) {
        return departmentService.getDepartmentById(departmentId);
    }
    @PutMapping("/{departmentId}")
    public Department updateDepartment(
            @PathVariable Integer departmentId,
            @RequestBody Department department) {
        return departmentService.updateDepartment(departmentId, department);
    }
    @DeleteMapping("/{departmentId}")
    public void deleteDepartment(@PathVariable Integer departmentId) {
        departmentService.deleteDepartment(departmentId);
    }
}