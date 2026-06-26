package com.clinic.repository;

import com.clinic.entity.Doctor;
import com.clinic.entity.DoctorAvailability;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;

import java.util.List;

public interface DoctorAvailabilityRepository
        extends JpaRepository<DoctorAvailability, Long> {

    List<DoctorAvailability> findByDoctor(
            Doctor doctor);

    DoctorAvailability
    findByDoctorAndAvailableDateAndAvailableTime(

            Doctor doctor,

            LocalDate availableDate,

            LocalTime availableTime
    );

    List<DoctorAvailability>
    findByDoctorAndAvailableDate(

            Doctor doctor,

            LocalDate availableDate
    );
}