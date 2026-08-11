import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface LeaveRequest {
  leaveRequestId?: number;
  employeeId: number;
  employeeName?: string;
  leaveTypeId: number;
  leaveTypeName?: string;
  startDate: string;
  endDate: string;
  workingDays?: number;
  status?: string;
  comment?: string;
  attachmentPath?: string;
}
@Injectable({
  providedIn: 'root'
})
export class LeaveRequestService {
  private apiUrl = 'http://localhost:8081/api/leave-requests';
  constructor(
    private http: HttpClient
  ) {}
  getLeaveRequests(): Observable<LeaveRequest[]> {
    return this.http.get<LeaveRequest[]>(this.apiUrl);
  }
  createLeaveRequest(
    request: LeaveRequest
  ): Observable<LeaveRequest> {
    return this.http.post<LeaveRequest>(
      this.apiUrl,
      request
    );
  }
  getLeaveRequestById(
    id:number
  ): Observable<LeaveRequest> {
    return this.http.get<LeaveRequest>(
      `${this.apiUrl}/${id}`
    );
  }
  deleteLeaveRequest(
    id:number
  ): Observable<void> {
    return this.http.delete<void>(
      `${this.apiUrl}/${id}`
    );
  }
  updateStatus(
    id:number,
    data:any
  ): Observable<LeaveRequest> {
    return this.http.put<LeaveRequest>(
      `${this.apiUrl}/${id}/status`,
      data
    );
  }
}
