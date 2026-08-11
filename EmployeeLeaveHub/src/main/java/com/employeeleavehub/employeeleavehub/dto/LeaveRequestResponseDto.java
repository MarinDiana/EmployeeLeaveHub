package com.employeeleavehub.employeeleavehub.dto;

import com.employeeleavehub.employeeleavehub.enums.LeaveRequestStatus;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public class LeaveRequestResponseDto {
    private Integer leaveRequestId;
    private Integer employeeId;
    private String employeeName;
    private Integer leaveTypeId;
    private String leaveTypeName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer workingDays;
    private LeaveRequestStatus status;
    private String comment;
    private String attachmentPath;
}