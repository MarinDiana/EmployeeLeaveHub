package com.employeeleavehub.employeeleavehub.repository;

import com.employeeleavehub.employeeleavehub.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Integer> {
    @Query("""
        SELECT lr FROM LeaveRequest lr
        WHERE lr.employee.department.deptId = :departmentId
        AND lr.status = com.employeeleavehub.employeeleavehub.enums.LeaveRequestStatus.APPROVED
        AND lr.startDate <= :endDate
        AND lr.endDate >= :startDate
        """)
    List<LeaveRequest> findApprovedRequestsByDepartmentAndPeriod(
            @Param("departmentId") Integer departmentId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );
}