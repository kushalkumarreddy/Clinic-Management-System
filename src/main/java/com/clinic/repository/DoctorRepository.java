package com.clinic.repository;

import com.clinic.entity.Doctor;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorRepository
        extends JpaRepository<Doctor, Long> {

    Doctor findByEmail(String email);

    List<Doctor> findBySpecializationContainingIgnoreCase(
            String specialization);
}