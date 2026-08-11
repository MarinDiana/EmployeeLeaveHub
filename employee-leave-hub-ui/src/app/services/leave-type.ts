import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface LeaveType {
  leaveTypeId?: number;
  name: string;
  typeName: string;
  code: string;
  maxDays: number;
  requiresAttachment: boolean;
  requiresApproval: boolean;
  paid: boolean;
}

@Injectable({
  providedIn: 'root'
})
export class LeaveTypeService {
  private apiUrl = 'http://localhost:8081/api/leave-types';
  constructor(
    private http: HttpClient
  ) {}
  getLeaveTypes(): Observable<LeaveType[]> {
    return this.http.get<LeaveType[]>(this.apiUrl);
  }
  createLeaveType(
    leaveType: LeaveType
  ): Observable<LeaveType> {
    return this.http.post<LeaveType>(
      this.apiUrl,
      leaveType
    );
  }
  updateLeaveType(
    id: number,
    leaveType: LeaveType
  ): Observable<LeaveType> {
    return this.http.put<LeaveType>(
      `${this.apiUrl}/${id}`,
      leaveType
    );
  }
  deleteLeaveType(
    id: number
  ): Observable<void> {
    return this.http.delete<void>(
      `${this.apiUrl}/${id}`
    );
  }
}
