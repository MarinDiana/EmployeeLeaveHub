package com.employeeleavehub.employeeleavehub.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.employeeleavehub.employeeleavehub.enums.LeaveRequestStatus;
import java.time.LocalDateTime;

@Entity
@Table(name = "leave_workflow")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LeaveWorkflow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "workflow_id")
    private Integer workflowId;
    @ManyToOne
    @JoinColumn(name = "leave_request_id", nullable = false)
    private LeaveRequest leaveRequest;
    @ManyToOne
    @JoinColumn(name = "empl_id", nullable = false)
    private Employee employee;
    @Enumerated(EnumType.STRING)
    @Column(name = "old_status", nullable = false)
    private LeaveRequestStatus oldStatus;
    @Enumerated(EnumType.STRING)
    @Column(name = "current_status", nullable = false)
    private LeaveRequestStatus currentStatus;
    @Column(name = "changed_at", nullable = false)
    private LocalDateTime changedAt;
    @Column(name = "comment")
    private String comment;
}