package com.employeeleavehub.employeeleavehub.dto;

import com.employeeleavehub.employeeleavehub.enums.LeaveRequestStatus;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class LeaveWorkflowResponseDto {
    private Integer workflowId;
    private Integer leaveRequestId;
    private Integer employeeId;
    private String employeeName;
    private LeaveRequestStatus oldStatus;
    private LeaveRequestStatus currentStatus;
    private LocalDateTime changedAt;
    private String comment;
}