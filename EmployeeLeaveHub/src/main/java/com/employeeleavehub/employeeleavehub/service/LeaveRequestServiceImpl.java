package com.employeeleavehub.employeeleavehub.service;

import com.employeeleavehub.employeeleavehub.dto.CreateLeaveRequestDto;
import com.employeeleavehub.employeeleavehub.dto.LeaveRequestResponseDto;
import com.employeeleavehub.employeeleavehub.repository.EmployeeRepository;
import com.employeeleavehub.employeeleavehub.repository.LeaveRequestRepository;
import com.employeeleavehub.employeeleavehub.repository.LeaveTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.employeeleavehub.employeeleavehub.entity.Employee;
import com.employeeleavehub.employeeleavehub.entity.LeaveType;
import com.employeeleavehub.employeeleavehub.entity.LeaveRequest;
import com.employeeleavehub.employeeleavehub.enums.LeaveRequestStatus;
import java.util.List;
import com.employeeleavehub.employeeleavehub.dto.UpdateLeaveStatusDto;
import com.employeeleavehub.employeeleavehub.repository.LeaveWorkflowRepository;
import com.employeeleavehub.employeeleavehub.entity.LeaveWorkflow;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LeaveRequestServiceImpl implements LeaveRequestService {
    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;
    private final LeaveTypeRepository leaveTypeRepository;
    private final LeaveWorkflowRepository leaveWorkflowRepository;
    private final WorkingDaysService workingDaysService;
    private final LeaveValidationService leaveValidationService;
    @Override
    public LeaveRequestResponseDto createLeaveRequest(CreateLeaveRequestDto dto) {
        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("The employee was not found."));
        LeaveType leaveType = leaveTypeRepository.findById(dto.getLeaveTypeId())
                .orElseThrow(() -> new RuntimeException("The leave type was not found."));
        if (dto.getEndDate().isBefore(dto.getStartDate())) {
            throw new RuntimeException("The end date cannot be before the start date.");
        }
        LeaveRequest leaveRequest = new LeaveRequest();
        leaveRequest.setEmployee(employee);
        leaveRequest.setLeaveType(leaveType);
        leaveRequest.setStartDate(dto.getStartDate());
        leaveRequest.setEndDate(dto.getEndDate());
        leaveRequest.setComment(dto.getComment());
        leaveRequest.setStatus(LeaveRequestStatus.PENDING);
        int workingDays = workingDaysService.calculateWorkingDays(
                dto.getStartDate(),
                dto.getEndDate()
        );
        if (employee.getAvailableLeaveDays() < workingDays) {
            throw new RuntimeException("There are not enough vacation days available.");
        }
        if (leaveValidationService.hasDepartmentConflict(
                dto.getStartDate(),
                dto.getEndDate(),
                employee.getDepartment().getDeptId())) {
            throw new RuntimeException(
                    "There is already approved leave for the department during this period."
            );
        }
        leaveRequest.setWorkingDays(workingDays);
        LeaveRequest savedLeaveRequest = leaveRequestRepository.save(leaveRequest);
        return mapToResponseDto(savedLeaveRequest);
    }

    @Override
    public List<LeaveRequestResponseDto> getAllLeaveRequests() {
        return leaveRequestRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Override
    public LeaveRequestResponseDto getLeaveRequestById(Integer id) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));
        return mapToResponseDto(leaveRequest);
    }

    @Override
    public void deleteLeaveRequest(Integer id) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));
        leaveWorkflowRepository.deleteAll(
                leaveWorkflowRepository
                        .findByLeaveRequest_LeaveRequestIdOrderByChangedAtAsc(id)
        );
        leaveRequestRepository.delete(leaveRequest);
    }
    @Override
    public LeaveRequestResponseDto updateLeaveRequestStatus(
            Integer leaveRequestId,
            UpdateLeaveStatusDto updateLeaveStatusDto) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveRequestId)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));
        LeaveRequestStatus oldStatus = leaveRequest.getStatus();
        LeaveWorkflow workflow = new LeaveWorkflow();
        workflow.setLeaveRequest(leaveRequest);
        workflow.setOldStatus(oldStatus);
        workflow.setCurrentStatus(updateLeaveStatusDto.getStatus());
        workflow.setChangedAt(LocalDateTime.now());
        workflow.setEmployee(leaveRequest.getEmployee());
        workflow.setComment(updateLeaveStatusDto.getComment());
        if (updateLeaveStatusDto.getStatus() == LeaveRequestStatus.APPROVED
                && oldStatus != LeaveRequestStatus.APPROVED) {
            Employee employee = leaveRequest.getEmployee();
            employee.setAvailableLeaveDays(
                    employee.getAvailableLeaveDays() - leaveRequest.getWorkingDays()
            );
            employeeRepository.save(employee);
        }
        leaveRequest.setStatus(updateLeaveStatusDto.getStatus());
        leaveRequest.setComment(updateLeaveStatusDto.getComment());
        leaveRequestRepository.save(leaveRequest);
        leaveWorkflowRepository.save(workflow);
        return mapToResponseDto(leaveRequest);
    }
    private LeaveRequestResponseDto mapToResponseDto(LeaveRequest leaveRequest) {
        LeaveRequestResponseDto responseDto = new LeaveRequestResponseDto();
        responseDto.setLeaveRequestId(leaveRequest.getLeaveRequestId());
        responseDto.setEmployeeId(leaveRequest.getEmployee().getEmplId());
        responseDto.setEmployeeName(leaveRequest.getEmployee().getName());
        responseDto.setLeaveTypeId(leaveRequest.getLeaveType().getLeaveTypeId());
        responseDto.setLeaveTypeName(leaveRequest.getLeaveType().getName());
        responseDto.setStartDate(leaveRequest.getStartDate());
        responseDto.setEndDate(leaveRequest.getEndDate());
        responseDto.setWorkingDays(leaveRequest.getWorkingDays());
        responseDto.setStatus(leaveRequest.getStatus());
        responseDto.setComment(leaveRequest.getComment());
        responseDto.setAttachmentPath(leaveRequest.getAttachmentPath());
        return responseDto;
    }
}