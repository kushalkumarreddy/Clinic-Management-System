package com.clinic.controller;

import com.clinic.entity.Patient;
import com.clinic.entity.Role;

import com.clinic.repository.PatientRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegisterController {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/register")
    public String showRegisterPage(
            Model model) {

        model.addAttribute(
                "patient",
                new Patient());

        return "register";
    }

    @PostMapping("/savePatient")
    public String savePatient(
            @ModelAttribute Patient patient,
            Model model) {

        Patient existingPatient =
                patientRepository.findByEmail(
                        patient.getEmail());

        if (existingPatient != null) {

            model.addAttribute(
                    "error",
                    "Email already registered");

            return "register";
        }

        patient.setRole(
                Role.ROLE_PATIENT);

        patient.setPassword(
                passwordEncoder.encode(
                        patient.getPassword()));

        patientRepository.save(patient);

        return "redirect:/login";
    }
}