package com.hospital.doctorservice.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "doctors")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long doctorsId;

    private String doctorsName;
    private String doctorsMobile;
    private String doctorsEmail;
    private String doctorsAddress;
    private String doctorsPassword;
    private String doctorsUsername;
}