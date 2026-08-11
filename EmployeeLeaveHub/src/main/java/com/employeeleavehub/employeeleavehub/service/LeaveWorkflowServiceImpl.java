package com.employeeleavehub.employeeleavehub.service;

import com.employeeleavehub.employeeleavehub.repository.LeaveWorkflowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.employeeleavehub.employeeleavehub.dto.LeaveWorkflowResponseDto;
import java.util.List;
import com.employeeleavehub.employeeleavehub.entity.LeaveWorkflow;

@Service
@RequiredArgsConstructor
public class LeaveWorkflowServiceImpl implements LeaveWorkflowService {
    private final LeaveWorkflowRepository leaveWorkflowRepository;
    @Override
    public List<LeaveWorkflowResponseDto> getWorkflowByLeaveRequestId(Integer leaveRequestId) {
        List<LeaveWorkflow> workflows =
                leaveWorkflowRepository.findByLeaveRequest_LeaveRequestIdOrderByChangedAtAsc(leaveRequestId);
        return workflows.stream()
                .map(this::mapToResponseDto)
                .toList();
    }
    private LeaveWorkflowResponseDto mapToResponseDto(LeaveWorkflow workflow) {
        LeaveWorkflowResponseDto dto = new LeaveWorkflowResponseDto();
        dto.setWorkflowId(workflow.getWorkflowId());
        dto.setLeaveRequestId(workflow.getLeaveRequest().getLeaveRequestId());
        dto.setEmployeeId(workflow.getEmployee().getEmplId());
        dto.setEmployeeName(workflow.getEmployee().getName());
        dto.setOldStatus(workflow.getOldStatus());
        dto.setCurrentStatus(workflow.getCurrentStatus());
        dto.setChangedAt(workflow.getChangedAt());
        dto.setComment(workflow.getComment());
        return dto;
    }
}