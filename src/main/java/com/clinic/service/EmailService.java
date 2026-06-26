package com.clinic.service;

public interface EmailService {

    void sendAppointmentEmail(
            String toEmail,
            String patientName);
}