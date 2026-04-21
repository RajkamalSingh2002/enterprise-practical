package com.hospital.appointmentservice.controller;

import com.hospital.appointmentservice.model.Appointment;
import com.hospital.appointmentservice.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/appointments")
public class AppointmentViewController {

    @Autowired
    private AppointmentService appointmentService;

    // List all appointments
    @GetMapping
    public String listAppointments(Model model) {
        model.addAttribute("appointments", appointmentService.getAllAppointments());
        return "appointments/list";
    }

    // Show form to create a new appointment
    // Also fetches patients and doctors from other services for dropdowns
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        model.addAttribute("patients", appointmentService.getAllPatients());
        model.addAttribute("doctors", appointmentService.getAllDoctors());
        return "appointments/form";
    }

    // Save appointment (handles both create and update)
    @PostMapping("/save")
    public String saveAppointment(@ModelAttribute Appointment appointment) {
        appointmentService.saveAppointment(appointment);
        return "redirect:/appointments";
    }

    // Show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Appointment appt = appointmentService.getAppointmentById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found: " + id));
        model.addAttribute("appointment", appt);
        model.addAttribute("patients", appointmentService.getAllPatients());
        model.addAttribute("doctors", appointmentService.getAllDoctors());
        return "appointments/form";
    }

    // Delete appointment
    @GetMapping("/delete/{id}")
    public String deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return "redirect:/appointments";
    }

    // View full details of one appointment
    // This is where RestTemplate + Jackson is clearly demonstrated
    @GetMapping("/view/{id}")
    public String viewAppointment(@PathVariable Long id, Model model) {
        Appointment appt = appointmentService.getAppointmentById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found: " + id));

        model.addAttribute("appointment", appt);

        // Calls patient-service via RestTemplate, Jackson maps response to PatientDTO
        model.addAttribute("patient",
                appointmentService.getPatientById(appt.getAppointmentPatientId()));

        // Calls doctor-service via RestTemplate, Jackson maps response to DoctorDTO
        model.addAttribute("doctor",
                appointmentService.getDoctorById(appt.getAppointmentDoctorId()));

        return "appointments/view";
    }
}