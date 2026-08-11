package com.employeeleavehub.employeeleavehub.dto;

import com.employeeleavehub.employeeleavehub.enums.LeaveRequestStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateLeaveStatusDto {
    private LeaveRequestStatus status;
    private String comment;
}