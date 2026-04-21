package com.hospital.appointmentservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DoctorDTO {

    private Long doctorsId;
    private String doctorsName;
    private String doctorsMobile;
    private String doctorsEmail;
    private String doctorsAddress;
    private String doctorsUsername;
}