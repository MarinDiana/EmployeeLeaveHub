import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { EmployeeService } from '../../services/employee.service';
import { Employee } from '../../models/employee';
import { DepartmentService, Department } from '../../services/department.service';

@Component({
  selector: 'app-employees',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './employees.html',
  styleUrl: './employees.css'
})
export class Employees implements OnInit {
  employees: Employee[] = [];
  departments: Department[] = [];
  showForm = false;
  editMode = false;
  newEmployee: Employee = this.createEmptyEmployee();
  selectedEmployeeId: number = 0;
  constructor(
    private employeeService: EmployeeService,
    private departmentService: DepartmentService,
    private cdr: ChangeDetectorRef
  ) {}
  ngOnInit(): void {
    this.loadEmployees();
    this.loadDepartments();
  }
  loadEmployees(): void {
    this.employeeService.getEmployees()
      .subscribe({
        next: (data) => {
          this.employees = data;
          this.cdr.detectChanges();
        },
        error: (err) => {
          console.error(
            "Error loading employees:",
            err
          );
        }
      });
  }
  loadDepartments(): void {
    this.departmentService.getDepartments()
      .subscribe({
        next: (data) => {
          this.departments = data;
        },
        error: (err) => {
          console.error(
            "Error loading departments:",
            err
          );
        }
      });
  }
  addEmployee(): void {
    const employeeToSend = {
      name: this.newEmployee.name,
      email: this.newEmployee.email,
      password: this.newEmployee.password,
      role: this.newEmployee.role,
      department: {
        deptId: this.newEmployee.department.deptId
      },
      annualLeaveDays: this.newEmployee.annualLeaveDays,
      availableLeaveDays: this.newEmployee.annualLeaveDays
    };
    this.employeeService.createEmployee(
      employeeToSend as Employee
    )
    .subscribe({
      next: () => {
        this.loadEmployees();
        this.showForm = false;
        this.newEmployee =
          this.createEmptyEmployee();
      },
      error: (err) => {
        console.error(
          "Cretion error:",
          err
        );
      }
    });
  }
  editEmployee(employee: Employee): void {
    this.editMode = true;
    this.selectedEmployeeId = employee.emplId!;
    this.newEmployee = {
      emplId: employee.emplId,
      name: employee.name,
      email: employee.email,
      password: employee.password,
      role: employee.role,
      department: {
        deptId: employee.department?.deptId ?? 1,
        departmentName: employee.department?.departmentName ?? ''
      },
      annualLeaveDays: employee.annualLeaveDays,
      availableLeaveDays: employee.availableLeaveDays
    };
    this.showForm = true;
  }
  updateEmployee(): void {
    this.newEmployee.availableLeaveDays =
      this.newEmployee.annualLeaveDays;
    this.employeeService.updateEmployee(
      this.selectedEmployeeId,
      this.newEmployee
    )
    .subscribe({
      next: () => {
        this.loadEmployees();
        this.showForm = false;
        this.editMode = false;
        this.newEmployee =
          this.createEmptyEmployee();
      },
      error: (err) => {
        console.error(
          "UPDATE ERROR:",
          err
        );
      }
    });
  }
  deleteEmployee(id:number): void {
    this.employeeService.deleteEmployee(id)
      .subscribe({
        next: () => {
          this.loadEmployees();
        },
        error: (err) => {
          console.error(
            "Deletion erro:",
            err
          );
        }
      });
  }
  createEmptyEmployee(): Employee {
    return {
     name: '',
      email: '',
      password: '',
      role: 'USER',
      department: {
        deptId: 1,
        departmentName: ''
      },
      annualLeaveDays: 21,
      availableLeaveDays: 21
    };
  }
}
