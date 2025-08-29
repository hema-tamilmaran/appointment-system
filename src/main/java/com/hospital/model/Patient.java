package com.hospital.appointment.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String doctorName;
    private String specialty;
    private String appointmentTime;
    private String password; // for login

    public Patient() {}

    public Patient(String name, String doctorName, String specialty, String appointmentTime, String password) {
        this.name = name;
        this.doctorName = doctorName;
        this.specialty = specialty;
        this.appointmentTime = appointmentTime;
        this.password = password;
    }

    // Getters and setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }

    public String getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(String appointmentTime) { this.appointmentTime = appointmentTime; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
