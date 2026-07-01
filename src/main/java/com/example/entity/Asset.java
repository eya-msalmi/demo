package com.example.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Asset {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String type; // LAPTOP, MONITOR, PHONE
    private String serialNumber;
    
    private LocalDate purchaseDate;
    
    @ManyToOne
    @JoinColumn(name = "assigned_to_id")
    private Employee assignedTo;
    
    private String status; // AVAILABLE, IN_USE, MAINTENANCE, RETIRED
}
