package com.example.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action; // CREATE, UPDATE, DELETE
    private String entityName; // Employee, LeaveRequest, etc.
    private Long entityId;
    
    private String performedBy; // Username
    private LocalDateTime timestamp;
    
    @Column(length = 1000)
    private String details;
}
