package com.hospital.appointmentservice.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "appointments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointmentId;

    private String appointmentNumber;
    private String appointmentType;

    private LocalDate appointmentDate;

    private String appointmentDescription;

    // Stores the ID of the doctor (from doctor-service)
    private Long appointmentDoctorId;

    // Stores the ID of the patient (from patient-service)
    private Long appointmentPatientId;
}