import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { DepartmentService } from '../../services/department.service';
import { EmployeeService } from '../../services/employee.service';

interface Department {
  deptId?: number;
  departmentName: string;
  manager?: any;
  maxAbsentEmployees?: number;
}

@Component({
  selector: 'app-departments',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './departments.html',
  styleUrl: './departments.css',
})
export class Departments implements OnInit {
  departments: Department[] = [];
  employees: any[] = [];
  showForm = false;
  editMode = false;
  selectedDepartmentId = 0;
  newDepartment: Department = this.createEmptyDepartment();
  constructor(
    private departmentService: DepartmentService,
    private employeeService: EmployeeService,
    private cdr: ChangeDetectorRef
  ) {}
  ngOnInit(): void {
    this.loadDepartments();
    this.loadEmployees();
  }
  loadDepartments(): void {
    this.departmentService.getDepartments()
      .subscribe({
        next: (data) => {
          this.departments = data;
          this.cdr.detectChanges();
        },
        error: (err) => {
          console.error("Error loading departments:", err);
        }
      });
  }
  loadEmployees(): void {
    this.employeeService.getEmployees()
      .subscribe({
        next: (data) => {
          this.employees = data;
        },
        error: (err) => {
          console.error("Error loading employees:", err);
        }
      });
  }
  addDepartment(): void {
    const departmentToSend = {
      departmentName: this.newDepartment.departmentName,
      manager: this.newDepartment.manager,
      maxAbsentEmployees: this.newDepartment.maxAbsentEmployees
    };
    this.departmentService.createDepartment(departmentToSend as any)
      .subscribe({
        next: () => {
          this.loadDepartments();
          this.showForm = false;
          this.newDepartment = this.createEmptyDepartment();
        },
        error: (err) => {
          console.error("Error creating department:", err);
        }
      });
  }
  editDepartment(department: Department): void {
    this.editMode = true;
    this.showForm = true;
    this.selectedDepartmentId = department.deptId!;
    this.newDepartment = {
     ...department,
      manager: department.manager
    };
  }
  updateDepartment(): void {
    const departmentToSend = {
      departmentName: this.newDepartment.departmentName,
      manager: this.newDepartment.manager,
      maxAbsentEmployees: this.newDepartment.maxAbsentEmployees
    };
    this.departmentService.updateDepartment(
      this.selectedDepartmentId,
      departmentToSend as any
    )
    .subscribe({
      next: () => {
        this.loadDepartments();
        this.showForm = false;
        this.editMode = false;
        this.newDepartment = this.createEmptyDepartment();
      },
      error: (err) => {
        console.error("Update error:", err);
      }
    });
  }
  deleteDepartment(id:number): void {
    this.departmentService.deleteDepartment(id)
      .subscribe({
        next: () => {
          this.loadDepartments();
        },
        error: (err) => {
          console.error("Deletion error:", err);
        }
      });
  }
  createEmptyDepartment(): Department {
    return {
      departmentName: '',
      manager: null,
      maxAbsentEmployees: 5
    };
  }
}
