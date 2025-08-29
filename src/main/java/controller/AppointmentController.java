package com.hospital.appointment.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.appointment.model.Appointment;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private List<Appointment> appointments = new ArrayList<>();

    // Test endpoint to check if API works
    @GetMapping("/hello")
    public String hello() {
        return "Appointment System API is working!";
    }

    // Get all appointments
    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointments;
    }

    // Book a new appointment
    @PostMapping("/book")
    public Appointment bookAppointment(@RequestBody Appointment appointment) {
        appointments.add(appointment);
        return appointment;
    }
}
