package com.employeeleavehub.employeeleavehub.service;

import com.employeeleavehub.employeeleavehub.entity.LeaveType;
import com.employeeleavehub.employeeleavehub.repository.LeaveTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveTypeServiceImpl implements LeaveTypeService {
    private final LeaveTypeRepository leaveTypeRepository;
    @Override
    public LeaveType createLeaveType(LeaveType leaveType) {
        return leaveTypeRepository.save(leaveType);
    }
    @Override
    public List<LeaveType> getAllLeaveTypes() {
        return leaveTypeRepository.findAll();
    }
    @Override
    public LeaveType getLeaveTypeById(Integer leaveTypeId) {
        return leaveTypeRepository.findById(leaveTypeId)
                .orElseThrow(() -> new RuntimeException("Leave type not found"));
    }
    @Override
    public LeaveType updateLeaveType(Integer leaveTypeId, LeaveType leaveType) {
        LeaveType existingLeaveType = leaveTypeRepository.findById(leaveTypeId)
                .orElseThrow(() -> new RuntimeException("Leave type not found"));
        existingLeaveType.setName(leaveType.getName());
        existingLeaveType.setTypeName(leaveType.getTypeName());
        existingLeaveType.setCode(leaveType.getCode());
        existingLeaveType.setMaxDays(leaveType.getMaxDays());
        existingLeaveType.setRequiresAttachment(leaveType.getRequiresAttachment());
        existingLeaveType.setRequiresApproval(leaveType.getRequiresApproval());
        existingLeaveType.setPaid(leaveType.getPaid());
        System.out.println("UPDATE:");
        System.out.println(leaveType.getName());
        System.out.println(leaveType.getTypeName());
        System.out.println(leaveType.getCode());
        return leaveTypeRepository.save(existingLeaveType);
    }
    @Override
    public void deleteLeaveType(Integer leaveTypeId) {
        LeaveType leaveType = leaveTypeRepository.findById(leaveTypeId)
                .orElseThrow(() -> new RuntimeException("Leave type not found"));
        leaveTypeRepository.delete(leaveType);
    }
}