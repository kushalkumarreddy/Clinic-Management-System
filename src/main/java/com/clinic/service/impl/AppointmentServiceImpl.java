package com.clinic.service.impl;

import com.clinic.entity.Appointment;
import com.clinic.entity.AppointmentStatus;
import com.clinic.repository.AppointmentRepository;
import com.clinic.service.AppointmentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AppointmentServiceImpl
        implements AppointmentService {

    @Autowired
    private AppointmentRepository
            appointmentRepository;

    @Override
    public Appointment saveAppointment(
            Appointment appointment) {

        appointment.setStatus(
                AppointmentStatus.BOOKED);

        return appointmentRepository
                .save(appointment);
    }
}