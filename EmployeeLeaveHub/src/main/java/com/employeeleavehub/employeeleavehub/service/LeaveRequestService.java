package com.employeeleavehub.employeeleavehub.service;

import com.employeeleavehub.employeeleavehub.dto.CreateLeaveRequestDto;
import com.employeeleavehub.employeeleavehub.dto.LeaveRequestResponseDto;
import com.employeeleavehub.employeeleavehub.dto.UpdateLeaveStatusDto;
import java.util.List;

public interface LeaveRequestService {
    LeaveRequestResponseDto createLeaveRequest(CreateLeaveRequestDto dto);
    List<LeaveRequestResponseDto> getAllLeaveRequests();
    LeaveRequestResponseDto getLeaveRequestById(Integer id);
    void deleteLeaveRequest(Integer id);
    LeaveRequestResponseDto updateLeaveRequestStatus(
            Integer leaveRequestId,
            UpdateLeaveStatusDto updateLeaveStatusDto);
}