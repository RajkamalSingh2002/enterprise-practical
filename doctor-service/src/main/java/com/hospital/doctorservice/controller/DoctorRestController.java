package com.hospital.doctorservice.controller;

import com.hospital.doctorservice.model.Doctor;
import com.hospital.doctorservice.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorRestController {

    @Autowired
    private DoctorService doctorService;

    // GET all doctors
    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    // GET doctor by ID
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) {
        return doctorService.getDoctorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - create new doctor
    @PostMapping
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        return doctorService.saveDoctor(doctor);
    }

    // PUT - update existing doctor
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id, @RequestBody Doctor doctorDetails) {
        return doctorService.getDoctorById(id).map(doctor -> {
            doctor.setDoctorsName(doctorDetails.getDoctorsName());
            doctor.setDoctorsEmail(doctorDetails.getDoctorsEmail());
            doctor.setDoctorsMobile(doctorDetails.getDoctorsMobile());
            doctor.setDoctorsAddress(doctorDetails.getDoctorsAddress());
            doctor.setDoctorsUsername(doctorDetails.getDoctorsUsername());
            doctor.setDoctorsPassword(doctorDetails.getDoctorsPassword());
            return ResponseEntity.ok(doctorService.saveDoctor(doctor));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE doctor
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }
}