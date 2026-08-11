package com.employeeleavehub.employeeleavehub.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.employeeleavehub.employeeleavehub.enums.EmployeeRole;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "employee")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "empl_id")
    private Integer emplId;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "email", nullable = false, unique = true)
    private String email;
    @Column(name = "password", nullable = false)
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private EmployeeRole role;
    @ManyToOne
    @JoinColumn(name = "dept_id", nullable = false)
    @JsonProperty
    private Department department;
    @Column(name = "annual_leave_days", nullable = false)
    private Integer annualLeaveDays;
    @Column(name = "available_leave_days", nullable = false)
    private Integer availableLeaveDays;
}