package com.clinic.repository;

import com.clinic.entity.Appointment;
import com.clinic.entity.Doctor;
import com.clinic.entity.Patient;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;

import java.util.List;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    List<Appointment> findByDoctor(
            Doctor doctor);

    List<Appointment> findByPatient(
            Patient patient);

    Appointment findByDoctorAndAppointmentDateAndAppointmentTime(

            Doctor doctor,

            LocalDate appointmentDate,

            LocalTime appointmentTime
    );

    List<Appointment> findByAppointmentDate(
            LocalDate appointmentDate);
}