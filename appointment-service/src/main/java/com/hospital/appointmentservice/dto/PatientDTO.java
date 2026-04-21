package com.hospital.appointmentservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

// JsonIgnoreProperties prevents errors if patient-service
// returns extra fields we don't need here
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PatientDTO {

    private Long patientId;
    private String patientName;
    private String patientEmail;
    private String patientMobile;
    private String patientAddress;
    private String patientUsername;
}