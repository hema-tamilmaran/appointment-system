package com.hospital.appointment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.appointment.model.Patient;
import com.hospital.appointment.repository.PatientRepository;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientRepository patientRepository;

    // Get all patients
    @GetMapping
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // Register a new patient
    @PostMapping("/register")
    public Patient registerPatient(@RequestBody Patient patient) {
        return patientRepository.save(patient);
    }

    // Simple login by name + password
    @PostMapping("/login")
    public String loginPatient(@RequestBody Patient patient) {
        Patient existing = patientRepository.findByName(patient.getName());
        if (existing != null && existing.getPassword().equals(patient.getPassword())) {
            return "Login successful for " + existing.getName();
        } else {
            return "Invalid name or password";
        }
    }

    // Book or update appointment
    @PostMapping("/book")
    public String bookAppointment(@RequestBody Patient patient) {
        Patient existing = patientRepository.findById(patient.getId()).orElse(null);
        if (existing != null) {
            existing.setDoctorName(patient.getDoctorName());
            existing.setSpecialty(patient.getSpecialty());
            existing.setAppointmentTime(patient.getAppointmentTime());
            patientRepository.save(existing);
            return "Appointment booked for " + existing.getName() +
                   " with Dr. " + existing.getDoctorName() +
                   " at " + existing.getAppointmentTime();
        } else {
            return "Patient not found!";
        }
    }
}
