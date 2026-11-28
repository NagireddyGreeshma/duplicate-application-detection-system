package com.qsp.duplicate_application_detection_system.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "duplicate_checks")
@Setter
@Getter
@AllArgsConstructor
public class DuplicateCheck {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long existingApplicationId;
    private String submittedName;
    private String submittedEmail;
    private String submittedPhone;
    private String matchReason;
    private LocalDateTime detectedAt;
    
    private Double similarityScore;

    public DuplicateCheck() {
    }
}
