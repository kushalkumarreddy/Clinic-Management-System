package com.clinic.security;

import com.clinic.entity.Admin;
import com.clinic.entity.Doctor;
import com.clinic.entity.Patient;

import com.clinic.repository.AdminRepository;
import com.clinic.repository.DoctorRepository;
import com.clinic.repository.PatientRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService
        implements UserDetailsService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        Admin admin =
                adminRepository.findByEmail(email);

        if (admin != null) {

            return new User(
                    admin.getEmail(),
                    admin.getPassword(),
                    Collections.singletonList(
                            new SimpleGrantedAuthority(
                                    admin.getRole().name()))
            );
        }

        Doctor doctor =
                doctorRepository.findByEmail(email);

        if (doctor != null) {

            return new User(
                    doctor.getEmail(),
                    doctor.getPassword(),
                    Collections.singletonList(
                            new SimpleGrantedAuthority(
                                    doctor.getRole().name()))
            );
        }

        Patient patient =
                patientRepository.findByEmail(email);

        if (patient != null) {

            return new User(
                    patient.getEmail(),
                    patient.getPassword(),
                    Collections.singletonList(
                            new SimpleGrantedAuthority(
                                    patient.getRole().name()))
            );
        }

        throw new UsernameNotFoundException(
                "User not found");
    }
}