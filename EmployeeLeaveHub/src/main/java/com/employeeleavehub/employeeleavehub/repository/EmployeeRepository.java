package com.employeeleavehub.employeeleavehub.repository;

import com.employeeleavehub.employeeleavehub.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}