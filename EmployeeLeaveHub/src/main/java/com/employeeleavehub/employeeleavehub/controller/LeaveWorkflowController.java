package com.employeeleavehub.employeeleavehub.controller;
import com.employeeleavehub.employeeleavehub.service.LeaveWorkflowService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.employeeleavehub.employeeleavehub.dto.LeaveWorkflowResponseDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@RestController
@RequestMapping("/api/workflows")
@RequiredArgsConstructor
public class LeaveWorkflowController {
    private final LeaveWorkflowService leaveWorkflowService;
    @GetMapping("/{leaveRequestId}")
    public List<LeaveWorkflowResponseDto> getWorkflowByLeaveRequestId(
            @PathVariable Integer leaveRequestId) {
        return leaveWorkflowService.getWorkflowByLeaveRequestId(leaveRequestId);
    }
}