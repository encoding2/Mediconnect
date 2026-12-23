package com.edutech.progressive.service;

import java.util.List;

import com.edutech.progressive.entity.Appointment;

public interface AppointmentService {

    List<Appointment> getAllAppointments();

    Appointment getAppointmentById(int appointmentId);

    Integer createAppointment(Appointment appointment);

    void updateAppointment(Appointment appointment);

    List<Appointment> getAppointmentByClinic(int clinicId);

    List<Appointment> getAppointmentByPatient(int patientId);

    List<Appointment> getAppointmentByStatus(String status);
}