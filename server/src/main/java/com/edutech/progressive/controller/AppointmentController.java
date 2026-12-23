package com.edutech.progressive.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.edutech.progressive.entity.Appointment;
import com.edutech.progressive.service.impl.AppointmentServiceImpl;

@RestController
public class AppointmentController {

    @Autowired
    private AppointmentServiceImpl appointmentService;

    @GetMapping("/appointment")
    public ResponseEntity<List<Appointment>> getAllAppointment() {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(appointmentService.getAllAppointments());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/appointment")
    public ResponseEntity<Integer> createAppointment(@RequestBody Appointment appointment) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(appointmentService.createAppointment(appointment));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/appointment/{appointmentID}")
    public ResponseEntity<Void> updateAppointment(@PathVariable("appointmentID") int appointmentId,
                                                  @RequestBody Appointment appointment) {
        try {
            appointment.setAppointmentId(appointmentId);
            appointmentService.updateAppointment(appointment);
            return ResponseEntity.status(HttpStatus.OK).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/appointment/{appointmentID}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable("appointmentID") int appointmentId) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(appointmentService.getAppointmentById(appointmentId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/appointment/clinic/{clinicID}")
    public ResponseEntity<List<Appointment>> getAppointmentByClinic(@PathVariable("clinicID") int clinicId) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(appointmentService.getAppointmentByClinic(clinicId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/appointment/patient/{patientID}")
    public ResponseEntity<List<Appointment>> getAppointmentByPatient(@PathVariable("patientID") int patientId) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(appointmentService.getAppointmentByPatient(patientId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/appointment/status/{status}")
    public ResponseEntity<List<Appointment>> getAppointmentByStatus(@PathVariable("status") String status) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(appointmentService.getAppointmentByStatus(status));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}