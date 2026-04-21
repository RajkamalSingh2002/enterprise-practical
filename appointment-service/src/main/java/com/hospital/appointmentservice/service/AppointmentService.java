package com.hospital.appointmentservice.service;

import com.hospital.appointmentservice.dto.DoctorDTO;
import com.hospital.appointmentservice.dto.PatientDTO;
import com.hospital.appointmentservice.model.Appointment;
import com.hospital.appointmentservice.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private RestTemplate restTemplate;

    // Reads URLs from application.properties
    @Value("${patient.service.url}")
    private String patientServiceUrl;

    @Value("${doctor.service.url}")
    private String doctorServiceUrl;

    // ── CRUD Operations ──────────────────────────────────────

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepository.findById(id);
    }

    public Appointment saveAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }

    // ── RestTemplate calls to other services ─────────────────

    // Get all patients from patient-service (Jackson maps JSON → PatientDTO[])
    public PatientDTO[] getAllPatients() {
        try {
            return restTemplate.getForObject(patientServiceUrl, PatientDTO[].class);
        } catch (Exception e) {
            System.out.println("Could not reach patient-service: " + e.getMessage());
            return new PatientDTO[0];
        }
    }

    // Get all doctors from doctor-service (Jackson maps JSON → DoctorDTO[])
    public DoctorDTO[] getAllDoctors() {
        try {
            return restTemplate.getForObject(doctorServiceUrl, DoctorDTO[].class);
        } catch (Exception e) {
            System.out.println("Could not reach doctor-service: " + e.getMessage());
            return new DoctorDTO[0];
        }
    }

    // Get one patient by ID
    public PatientDTO getPatientById(Long id) {
        try {
            return restTemplate.getForObject(patientServiceUrl + "/" + id, PatientDTO.class);
        } catch (Exception e) {
            System.out.println("Patient not found with id: " + id);
            return null;
        }
    }

    // Get one doctor by ID
    public DoctorDTO getDoctorById(Long id) {
        try {
            return restTemplate.getForObject(doctorServiceUrl + "/" + id, DoctorDTO.class);
        } catch (Exception e) {
            System.out.println("Doctor not found with id: " + id);
            return null;
        }
    }
}