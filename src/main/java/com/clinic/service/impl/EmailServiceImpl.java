package com.clinic.service.impl;

import com.clinic.service.EmailService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.mail.SimpleMailMessage;

import org.springframework.mail.javamail.JavaMailSender;

import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl
        implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public void sendAppointmentEmail(
            String toEmail,
            String patientName) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(toEmail);

        message.setSubject(
                "Appointment Confirmation");

        message.setText(

                "Hello " + patientName +

                ", your appointment has been booked successfully."

        );

        mailSender.send(message);
    }
}