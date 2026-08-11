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
