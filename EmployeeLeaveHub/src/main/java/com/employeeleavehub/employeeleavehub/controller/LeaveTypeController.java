package com.employeeleavehub.employeeleavehub.controller;

import com.employeeleavehub.employeeleavehub.service.LeaveTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.employeeleavehub.employeeleavehub.entity.LeaveType;
import java.util.List;

@RestController
@RequestMapping("/api/leave-types")
@RequiredArgsConstructor
public class LeaveTypeController {
    private final LeaveTypeService leaveTypeService;
    @PostMapping
    public LeaveType createLeaveType(@RequestBody LeaveType leaveType) {
        return leaveTypeService.createLeaveType(leaveType);
    }
    @GetMapping
    public List<LeaveType> getAllLeaveTypes() {
        return leaveTypeService.getAllLeaveTypes();
    }
    @GetMapping("/{leaveTypeId}")
    public LeaveType getLeaveTypeById(@PathVariable Integer leaveTypeId) {
        return leaveTypeService.getLeaveTypeById(leaveTypeId);
    }
    @PutMapping("/{leaveTypeId}")
    public LeaveType updateLeaveType(
            @PathVariable Integer leaveTypeId,
            @RequestBody LeaveType leaveType) {

        return leaveTypeService.updateLeaveType(leaveTypeId, leaveType);
    }
    @DeleteMapping("/{leaveTypeId}")
    public void deleteLeaveType(@PathVariable Integer leaveTypeId) {
        leaveTypeService.deleteLeaveType(leaveTypeId);
    }
}