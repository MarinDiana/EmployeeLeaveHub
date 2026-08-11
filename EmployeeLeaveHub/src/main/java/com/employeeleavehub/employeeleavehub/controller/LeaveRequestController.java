package com.employeeleavehub.employeeleavehub.controller;
import com.employeeleavehub.employeeleavehub.service.LeaveRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.employeeleavehub.employeeleavehub.dto.CreateLeaveRequestDto;
import com.employeeleavehub.employeeleavehub.dto.LeaveRequestResponseDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import com.employeeleavehub.employeeleavehub.dto.UpdateLeaveStatusDto;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/leave-requests")
@RequiredArgsConstructor
public class LeaveRequestController {
    private final LeaveRequestService leaveRequestService;
    @PostMapping
    public LeaveRequestResponseDto createLeaveRequest(@RequestBody CreateLeaveRequestDto dto) {
        return leaveRequestService.createLeaveRequest(dto);
    }
    @GetMapping
    public List<LeaveRequestResponseDto> getAllLeaveRequests() {
        return leaveRequestService.getAllLeaveRequests();
    }
    @GetMapping("/{id}")
    public LeaveRequestResponseDto getLeaveRequestById(@PathVariable Integer id) {
        return leaveRequestService.getLeaveRequestById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteLeaveRequest(@PathVariable Integer id) {
        leaveRequestService.deleteLeaveRequest(id);
    }
    @PutMapping("/{leaveRequestId}/status")
    public LeaveRequestResponseDto updateLeaveRequestStatus(
            @PathVariable Integer leaveRequestId,
            @RequestBody UpdateLeaveStatusDto updateLeaveStatusDto) {
        return leaveRequestService.updateLeaveRequestStatus(
                leaveRequestId,
                updateLeaveStatusDto);
    }
}