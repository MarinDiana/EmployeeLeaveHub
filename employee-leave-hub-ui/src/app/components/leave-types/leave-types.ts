import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { LeaveTypeService, LeaveType } from '../../services/leave-type';

@Component({
  selector: 'app-leave-types',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './leave-types.html',
  styleUrl: './leave-types.css'
})
export class LeaveTypes implements OnInit {
  leaveTypes: LeaveType[] = [];
  showForm = false;
  editMode = false;
  selectedLeaveTypeId = 0;
  newLeaveType: LeaveType = this.createEmptyLeaveType();
  constructor(
    private leaveTypeService: LeaveTypeService,
    private cdr: ChangeDetectorRef
  ) {}
  ngOnInit(): void {
    this.loadLeaveTypes();
  }
  loadLeaveTypes(): void {
    this.leaveTypeService.getLeaveTypes()
      .subscribe({
        next: (data) => {
          this.leaveTypes = data;
          this.cdr.detectChanges();
        },
        error: (err) => {
          console.error("Error loading leave types:", err);
        }
      });
  }
  addLeaveType(): void {
    this.leaveTypeService.createLeaveType(this.newLeaveType)
      .subscribe({
        next: () => {
          this.loadLeaveTypes();
          this.showForm = false;
          this.newLeaveType = this.createEmptyLeaveType();
        },
        error: (err) => {
          console.error("Error creating leave type:", err);
        }
      });
  }
  editLeaveType(leaveType: LeaveType): void {
    this.editMode = true;
    this.showForm = true;
    this.selectedLeaveTypeId = leaveType.leaveTypeId!;
    this.newLeaveType = {
      ...leaveType
   };
  }
  updateLeaveType(): void {
    this.leaveTypeService.updateLeaveType(
      this.selectedLeaveTypeId,
      this.newLeaveType
    )
    .subscribe({
      next: () => {
        this.loadLeaveTypes();
        this.showForm = false;
        this.editMode = false;
        this.newLeaveType = this.createEmptyLeaveType();
      },
      error: (err) => {
        console.error("Error updating leave type:", err);
      }
    });
  }
  deleteLeaveType(id:number): void {
    this.leaveTypeService.deleteLeaveType(id)
     .subscribe({
        next: () => {
          this.loadLeaveTypes();
        },
        error: (err) => {
          console.error("Error deleting leave type:", err);
        }
      });
  }
  createEmptyLeaveType(): LeaveType {
    return {
      name: '',
      typeName: '',
      code: '',
      maxDays: 21,
      requiresAttachment: false,
      requiresApproval: true,
      paid: true
    };
  }
}
