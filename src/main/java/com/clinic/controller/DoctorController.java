package com.clinic.controller;

import com.clinic.entity.Appointment;
import com.clinic.entity.AppointmentStatus;
import com.clinic.entity.Doctor;
import com.clinic.entity.DoctorAvailability;

import com.clinic.repository.AppointmentRepository;
import com.clinic.repository.DoctorAvailabilityRepository;
import com.clinic.repository.DoctorRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.Authentication;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class DoctorController {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorAvailabilityRepository
            availabilityRepository;

    @GetMapping("/doctor/dashboard")
    public String doctorDashboard(
            Authentication authentication,
            Model model) {

        String email =
                authentication.getName();

        Doctor doctor =
                doctorRepository.findByEmail(email);

        List<Appointment> appointments =
                appointmentRepository.findByDoctor(
                        doctor);

        List<DoctorAvailability> availabilityList =
                availabilityRepository.findByDoctor(
                        doctor);

        model.addAttribute(
                "doctorName",
                doctor.getName());

        model.addAttribute(
                "appointments",
                appointments);

        model.addAttribute(
                "availability",
                new DoctorAvailability());

        model.addAttribute(
                "availabilityList",
                availabilityList);

        return "doctor-dashboard";
    }

    @PostMapping("/doctor/addAvailability")
    public String addAvailability(

            @ModelAttribute
            DoctorAvailability availability,

            Authentication authentication) {

        String email =
                authentication.getName();

        Doctor doctor =
                doctorRepository.findByEmail(email);

        availability.setDoctor(doctor);

        availabilityRepository.save(
                availability);

        return "redirect:/doctor/dashboard";
    }

    @GetMapping("/doctor/complete/{id}")
    public String completeAppointment(
            @PathVariable Long id) {

        Appointment appointment =
                appointmentRepository
                        .findById(id)
                        .orElse(null);

        appointment.setStatus(
                AppointmentStatus.COMPLETED);

        appointmentRepository.save(
                appointment);

        return "redirect:/doctor/dashboard";
    }

    @GetMapping("/doctor/cancel/{id}")
    public String cancelAppointment(
            @PathVariable Long id) {

        Appointment appointment =
                appointmentRepository
                        .findById(id)
                        .orElse(null);

        appointment.setStatus(
                AppointmentStatus.CANCELLED);

        appointmentRepository.save(
                appointment);

        return "redirect:/doctor/dashboard";
    }
}