package com.clinic.controller;

import com.clinic.entity.Doctor;
import com.clinic.entity.Role;

import com.clinic.repository.DoctorRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class DoctorRegisterController {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/doctorRegister")
    public String showDoctorRegisterPage(
            Model model) {

        model.addAttribute(
                "doctor",
                new Doctor());

        return "doctor-register";
    }

    @PostMapping("/saveDoctor")
    public String saveDoctor(
            @ModelAttribute Doctor doctor,
            Model model) {

        Doctor existingDoctor =
                doctorRepository.findByEmail(
                        doctor.getEmail());

        if (existingDoctor != null) {

            model.addAttribute(
                    "error",
                    "Email already registered");

            return "doctor-register";
        }

        doctor.setRole(
                Role.ROLE_DOCTOR);

        doctor.setPassword(
                passwordEncoder.encode(
                        doctor.getPassword()));

        doctorRepository.save(doctor);

        return "redirect:/login";
    }
}