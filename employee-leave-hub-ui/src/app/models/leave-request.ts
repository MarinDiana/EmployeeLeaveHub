export interface LeaveRequest {
  leaveRequestId?: number;
  employeeId: number;
  leaveTypeId: number;
  startDate: string;
  endData: string;
  workingDays?: number;
  status?: string;
  comment?: string;
  attachmentPath?: string;
}
