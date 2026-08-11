package com.employeeleavehub.employeeleavehub.repository;

import com.employeeleavehub.employeeleavehub.entity.LeaveWorkflow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LeaveWorkflowRepository extends JpaRepository<LeaveWorkflow, Integer> {
    List<LeaveWorkflow> findByLeaveRequest_LeaveRequestIdOrderByChangedAtAsc(Integer leaveRequestId);
}