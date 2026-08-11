package com.employeeleavehub.employeeleavehub.service;

import com.employeeleavehub.employeeleavehub.dto.LeaveWorkflowResponseDto;
import java.util.List;

public interface LeaveWorkflowService {
    List<LeaveWorkflowResponseDto> getWorkflowByLeaveRequestId(Integer leaveRequestId);
}