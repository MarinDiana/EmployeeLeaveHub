import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { LeaveWorkflowService, LeaveWorkflow } from '../../services/leave-workflow.service';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-leave-workflows',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './leave-workflows.html',
  styleUrl: './leave-workflows.css'
})
export class LeaveWorkflows implements OnInit {
  workflows: LeaveWorkflow[] = [];
  leaveRequestId: number = 0;
  constructor(
    private leaveWorkflowService: LeaveWorkflowService,
    private route: ActivatedRoute,
    private cdr: ChangeDetectorRef
  ) {}
  ngOnInit(): void {
    this.route.queryParams.subscribe(params => {
      const id = params['id'];
      if(id) {
        this.leaveRequestId = Number(id);
        this.loadWorkflow();
      }
    });
  }
  loadWorkflow(): void {
    if(!this.leaveRequestId) {
      return;
    }
    this.leaveWorkflowService
      .getWorkflowByLeaveRequestId(this.leaveRequestId)
      .subscribe({
        next: (data) => {
          this.workflows = data;
          this.cdr.detectChanges();
        },
        error: (err) => {
          console.error(
            "Workflow loading error:",
            err
          );
        }
      });
  }
}
