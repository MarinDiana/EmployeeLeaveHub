import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { LeaveRequestService, LeaveRequest } from '../../services/leave-request';
import { EmployeeService } from '../../services/employee.service';
import { LeaveTypeService } from '../../services/leave-type.service';
import { Employee } from '../../models/employee';
import { LeaveType } from '../../models/leave-type';
import { PdfService } from '../../services/pdf.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-leave-requests',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './leave-requests.html',
  styleUrl: './leave-requests.css',
})
export class LeaveRequests implements OnInit {
  leaveRequests: LeaveRequest[] = [];
  employees: Employee[] = [];
  leaveTypes: LeaveType[] = [];
  showForm = false;
  message = '';
  newRequest: LeaveRequest = this.createEmptyRequest();
  constructor(
    private leaveRequestService: LeaveRequestService,
    private employeeService: EmployeeService,
    private leaveTypeService: LeaveTypeService,
    private pdfService: PdfService,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}
  ngOnInit(): void {
    this.loadLeaveRequests();
    this.loadEmployees();
    this.loadLeaveTypes();
  }
  loadLeaveRequests(): void {
    this.leaveRequestService.getLeaveRequests()
      .subscribe({
        next: (data) => {
          this.leaveRequests = data;
          this.cdr.detectChanges();
        },
        error: (err) => {
          console.error("Error loading requests:", err);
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
          console.error("Employee error:", err);
        }
      });
  }
  loadLeaveTypes(): void {
    this.leaveTypeService.getLeaveTypes()
      .subscribe({
        next: (data) => {
          this.leaveTypes = data;
        },
        error: (err) => {
          console.error("Leave type error:", err);
        }
      });
  }
  addLeaveRequest(): void {
    this.leaveRequestService.createLeaveRequest(
      this.newRequest
    )
    .subscribe({
      next: () => {
        this.loadLeaveRequests();
        this.showForm = false;
        this.newRequest = this.createEmptyRequest();
      },
      error: (err) => {
        this.message = err.error.message;
        this.cdr.detectChanges();
      }
    });
  }
  approveRequest(id:number): void {
    this.leaveRequestService.updateStatus(
      id,
      {
        status: "APPROVED",
        comment: "Approved"
      }
    )
    .subscribe({
      next: () => {
        this.loadLeaveRequests();
      }
    });
  }
  rejectRequest(id:number): void {
    this.leaveRequestService.updateStatus(
      id,
      {
        status: "REJECTED",
        comment: "Rejected"
      }
    )
    .subscribe({
      next: () => {
        this.loadLeaveRequests();
      }
    });
  }
  deleteRequest(id:number): void {
    this.leaveRequestService.deleteLeaveRequest(id)
    .subscribe({
      next: () => {
        this.loadLeaveRequests();
      }
    });
  }
  downloadPdf(id: number): void {
    this.pdfService.generatePdf(id)
      .subscribe({
        next: (data: Blob) => {
          const file = new Blob([data], {
            type: 'application/pdf'
          });
          const fileURL = URL.createObjectURL(file);
          const link = document.createElement('a');
          link.href = fileURL;
          link.download = 'leave-request.pdf';
          link.click();
          URL.revokeObjectURL(fileURL);
        },
        error: (err) => {
          console.error("PDF generation error:", err);
        }
      });
  }
  openWorkflow(id: number): void {
    this.router.navigate([
      '/leave-workflows'
    ], {
      queryParams: {
        id: id
      }
    });
  }
  createEmptyRequest(): LeaveRequest {
    return {
      employeeId: 0,
      leaveTypeId: 0,
      startDate: '',
      endDate: '',
      comment: ''
    };
  }
}
