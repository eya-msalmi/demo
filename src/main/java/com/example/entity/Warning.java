package com.example.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Warning {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    private LocalDate dateIssued;
    private String reason;
    private String severity; // LOW, MEDIUM, HIGH

    @ManyToOne
    @JoinColumn(name = "issued_by_id")
    private User issuedBy; // RH or Manager
}
