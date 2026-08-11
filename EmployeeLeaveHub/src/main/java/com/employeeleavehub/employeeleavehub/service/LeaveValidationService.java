package com.employeeleavehub.employeeleavehub.service;

import com.employeeleavehub.employeeleavehub.repository.LeaveRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import com.employeeleavehub.employeeleavehub.entity.LeaveRequest;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveValidationService {
    private final LeaveRequestRepository leaveRequestRepository;
    public boolean hasDepartmentConflict(
            LocalDate startDate,
            LocalDate endDate,
            Integer departmentId) {
        List<LeaveRequest> requests =
                leaveRequestRepository.findApprovedRequestsByDepartmentAndPeriod(
                        departmentId,
                        startDate,
                        endDate
                );
        return !requests.isEmpty();
    }
}