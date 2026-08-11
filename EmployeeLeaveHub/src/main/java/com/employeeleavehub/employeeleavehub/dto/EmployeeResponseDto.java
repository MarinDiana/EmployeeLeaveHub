package com.employeeleavehub.employeeleavehub.dto;
import com.employeeleavehub.employeeleavehub.enums.EmployeeRole;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeResponseDto {
    private Integer emplId;
    private String name;
    private String email;
    private EmployeeRole role;
    private String departmentName;
    private Integer annualLeaveDays;
    private Integer availableLeaveDays;
}