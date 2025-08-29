package com.hospital.appointment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospital.appointment.model.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Find patient by name (for login)
    Patient findByName(String name);
}
