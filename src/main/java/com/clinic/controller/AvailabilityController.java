package com.clinic.controller;

import com.clinic.entity.Doctor;
import com.clinic.entity.DoctorAvailability;

import com.clinic.repository.DoctorAvailabilityRepository;
import com.clinic.repository.DoctorRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
public class AvailabilityController {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DoctorAvailabilityRepository availabilityRepository;

    @GetMapping("/patient/getSlots")
    public List<DoctorAvailability> getSlots(

            @RequestParam Long doctorId,

            @RequestParam String date) {

        Doctor doctor =
                doctorRepository.findById(doctorId)
                        .orElse(null);

        return availabilityRepository
                .findByDoctorAndAvailableDate(
                        doctor,
                        LocalDate.parse(date));
    }
}