package com.hospital.patientservice.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "patients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long patientId;

    private String patientMobile;
    private String patientEmail;
    private String patientName;
    private String patientPassword;
    private String patientAddress;
    private String patientUsername;
}