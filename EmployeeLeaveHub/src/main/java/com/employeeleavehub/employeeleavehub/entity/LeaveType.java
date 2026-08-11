package com.employeeleavehub.employeeleavehub.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "leave_type")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LeaveType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "type_id")
    private Integer leaveTypeId;
    @Column(name = "name", nullable = false, unique = true)
    private String name;
    @Column(name = "type_name", nullable = false)
    private String typeName;
    @Column(name = "code", nullable = false, unique = true)
    private String code;
    @Column(name = "max_days", nullable = false)
    private Integer maxDays;
    @Column(name = "requires_attachment", nullable = false)
    private Boolean requiresAttachment;
    @Column(name = "requires_approval", nullable = false)
    private Boolean requiresApproval;
    @Column(name = "paid", nullable = false)
    private Boolean paid;
}