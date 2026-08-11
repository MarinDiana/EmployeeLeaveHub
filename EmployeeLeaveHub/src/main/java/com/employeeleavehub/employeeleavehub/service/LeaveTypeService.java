package com.employeeleavehub.employeeleavehub.service;

import com.employeeleavehub.employeeleavehub.entity.LeaveType;
import java.util.List;

public interface LeaveTypeService {
    LeaveType createLeaveType(LeaveType leaveType);
    List<LeaveType> getAllLeaveTypes();
    LeaveType getLeaveTypeById(Integer leaveTypeId);
    LeaveType updateLeaveType(Integer leaveTypeId, LeaveType leaveType);
    void deleteLeaveType(Integer leaveTypeId);
}