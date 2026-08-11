import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { EmployeeService } from '../../services/employee.service';
import { DepartmentService } from '../../services/department.service';
import { LeaveTypeService } from '../../services/leave-type.service';
import { LeaveRequestService } from '../../services/leave-request';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink
  ],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css',
})
export class Dashboard implements OnInit {
  totalEmployees = 0;
  totalDepartments = 0;
  totalLeaveTypes = 0;
  totalRequests = 0;
  recentRequests:any[] = [];

  constructor(
    private employeeService: EmployeeService,
    private departmentService: DepartmentService,
    private leaveTypeService: LeaveTypeService,
    private leaveRequestService: LeaveRequestService,
    private cdr: ChangeDetectorRef
  ){}

  ngOnInit(): void {
    this.loadDashboard();
  }

  loadDashboard(): void {
    this.employeeService.getEmployees()
      .subscribe(data => {
        this.totalEmployees = data.length;
      });
    this.departmentService.getDepartments()
      .subscribe(data => {
        this.totalDepartments = data.length;
      });
    this.leaveTypeService.getLeaveTypes()
      .subscribe(data => {
        this.totalLeaveTypes = data.length;
      });
    this.leaveRequestService.getLeaveRequests()
      .subscribe(data => {
        this.totalRequests = data.length;
        this.recentRequests = data.reverse();
        this.cdr.detectChanges();
      });
  }
}
