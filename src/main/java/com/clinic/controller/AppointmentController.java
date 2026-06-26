package com.clinic.controller;

import com.clinic.entity.Appointment;
import com.clinic.entity.Doctor;
import com.clinic.entity.DoctorAvailability;
import com.clinic.entity.Patient;

import com.clinic.repository.AppointmentRepository;
import com.clinic.repository.DoctorAvailabilityRepository;
import com.clinic.repository.DoctorRepository;
import com.clinic.repository.PatientRepository;

import com.clinic.service.AppointmentService;
import com.clinic.service.EmailService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.Authentication;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
public class AppointmentController {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorAvailabilityRepository
            availabilityRepository;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private EmailService emailService;

    @GetMapping("/patient/book")
    public String showBookingPage(

            @RequestParam(
                    value = "specialization",
                    required = false)
            String specialization,

            Model model) {

        model.addAttribute(
                "appointment",
                new Appointment());

        List<Doctor> doctors;

        if (specialization != null &&
                !specialization.isEmpty()) {

            doctors =
                    doctorRepository
                            .findBySpecializationContainingIgnoreCase(
                                    specialization);

        } else {

            doctors =
                    doctorRepository.findAll();
        }

        model.addAttribute(
                "doctors",
                doctors);

        return "book-appointment";
    }

    @PostMapping("/patient/saveAppointment")
    public String saveAppointment(

            @ModelAttribute Appointment appointment,

            @RequestParam("doctorId")
            Long doctorId,

            Authentication authentication,

            Model model) {

        if (appointment.getAppointmentDate()
                .isBefore(LocalDate.now())) {

            model.addAttribute(
                    "error",
                    "Past dates are not allowed");

            model.addAttribute(
                    "appointment",
                    new Appointment());

            model.addAttribute(
                    "doctors",
                    doctorRepository.findAll());

            return "book-appointment";
        }

        Doctor doctor =
                doctorRepository.findById(doctorId)
                        .orElse(null);

        DoctorAvailability availableSlot =
                availabilityRepository
                        .findByDoctorAndAvailableDateAndAvailableTime(

                                doctor,

                                appointment.getAppointmentDate(),

                                appointment.getAppointmentTime()
                        );

        if (availableSlot == null) {

            model.addAttribute(
                    "error",
                    "Selected slot is not available");

            model.addAttribute(
                    "appointment",
                    new Appointment());

            model.addAttribute(
                    "doctors",
                    doctorRepository.findAll());

            return "book-appointment";
        }

        Appointment existingAppointment =
                appointmentRepository
                        .findByDoctorAndAppointmentDateAndAppointmentTime(

                                doctor,

                                appointment.getAppointmentDate(),

                                appointment.getAppointmentTime());

        if (existingAppointment != null) {

            model.addAttribute(
                    "error",
                    "This slot is already booked");

            model.addAttribute(
                    "appointment",
                    new Appointment());

            model.addAttribute(
                    "doctors",
                    doctorRepository.findAll());

            return "book-appointment";
        }

        String email =
                authentication.getName();

        Patient patient =
                patientRepository.findByEmail(email);

        appointment.setDoctor(doctor);

        appointment.setPatient(patient);

        appointmentService
                .saveAppointment(appointment);

        availabilityRepository.delete(
                availableSlot);

        emailService.sendAppointmentEmail(

                patient.getEmail(),

                patient.getName()
        );

        return "redirect:/patient/dashboard";
    }
}