package com.ruralhealthcare.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "patients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String patientId; // Auto-generated string like PAT-001

    private String name;
    private Integer age;
    private String gender;
    private String disease;
    private String village;
    private String doctorAssigned;
    private LocalDate dateOfVisit;
    private String treatmentDetails;
    private Double medicineCost;
    private Double consultationCost;
    private Double totalCost;
    private String contactNumber;

    @PrePersist
    @PreUpdate
    public void calculateTotal() {
        this.totalCost = (medicineCost != null ? medicineCost : 0.0) + 
                         (consultationCost != null ? consultationCost : 0.0);
    }
}
