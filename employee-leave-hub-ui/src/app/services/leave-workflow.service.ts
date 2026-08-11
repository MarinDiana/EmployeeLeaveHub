import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface LeaveWorkflow {
  workflowId?: number;
  leaveRequestId: number;
  employeeId: number;
  employeeName: string;
  oldStatus: string;
  currentStatus: string;
  changedAt: string;
  comment: string;
}

@Injectable({
  providedIn: 'root'
})
export class LeaveWorkflowService {
  private apiUrl = 'http://localhost:8081/api/workflows';
  constructor(
    private http: HttpClient
  ) {}
  getWorkflowByLeaveRequestId(id:number): Observable<LeaveWorkflow[]> {
    return this.http.get<LeaveWorkflow[]>(
      `${this.apiUrl}/${id}`
    );
  }
}
