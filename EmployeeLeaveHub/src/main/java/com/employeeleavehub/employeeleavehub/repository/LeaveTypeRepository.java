package com.employeeleavehub.employeeleavehub.repository;

import com.employeeleavehub.employeeleavehub.entity.LeaveType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeaveTypeRepository extends JpaRepository<LeaveType, Integer> {

}