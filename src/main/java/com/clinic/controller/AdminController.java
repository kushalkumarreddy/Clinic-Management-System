package com.clinic.controller;

import com.clinic.entity.Admin;
import com.clinic.entity.Appointment;

import com.clinic.repository.AdminRepository;
import com.clinic.repository.AppointmentRepository;
import com.clinic.repository.DoctorRepository;
import com.clinic.repository.PatientRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.Authentication;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
public class AdminController {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private AdminRepository adminRepository;

    @GetMapping("/admin/dashboard")
    public String adminDashboard(

            Authentication authentication,

            @RequestParam(
                    value = "date",
                    required = false)
            String date,

            Model model) {

        String email =
                authentication.getName();

        Admin admin =
                adminRepository.findByEmail(email);

        model.addAttribute(
                "adminName",
                admin.getName());

        model.addAttribute(
                "totalDoctors",
                doctorRepository.count());

        model.addAttribute(
                "totalPatients",
                patientRepository.count());

        model.addAttribute(
                "totalAppointments",
                appointmentRepository.count());

        List<Appointment> appointments;

        if (date != null && !date.isEmpty()) {

            appointments =
                    appointmentRepository
                            .findByAppointmentDate(
                                    LocalDate.parse(date));

        } else {

            appointments =
                    appointmentRepository.findAll();
        }

        model.addAttribute(
                "doctors",
                doctorRepository.findAll());

        model.addAttribute(
                "patients",
                patientRepository.findAll());

        model.addAttribute(
                "appointments",
                appointments);

        return "admin-dashboard";
    }
}