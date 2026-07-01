package com.example.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    
    private String resumeUrl; // Link to stored resume
    
    @ManyToOne
    @JoinColumn(name = "job_offer_id")
    private JobOffer appliedJob;
    
    private LocalDate applicationDate;
    private String status; // APPLIED, INTERVIEWING, REJECTED, HIRED
}
