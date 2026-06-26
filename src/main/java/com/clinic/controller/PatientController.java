package com.clinic.controller;

import com.clinic.entity.Appointment;
import com.clinic.entity.Patient;

import com.clinic.repository.AppointmentRepository;
import com.clinic.repository.PatientRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.Authentication;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class PatientController {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @GetMapping("/patient/dashboard")
    public String patientDashboard(
            Authentication authentication,
            Model model) {

        String email =
                authentication.getName();

        Patient patient =
                patientRepository.findByEmail(email);

        List<Appointment> appointments =
                appointmentRepository
                        .findByPatient(patient);

        model.addAttribute(
                "patientName",
                patient.getName());

        model.addAttribute(
                "appointments",
                appointments);

        return "patient-dashboard";
    }
}