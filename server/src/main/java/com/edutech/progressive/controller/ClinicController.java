package com.edutech.progressive.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.edutech.progressive.entity.Clinic;
import com.edutech.progressive.exception.ClinicAlreadyExistsException;
import com.edutech.progressive.service.impl.ClinicServiceImplJpa;

@RestController
public class ClinicController {

    @Autowired
    private ClinicServiceImplJpa clinicServiceImplJpa;

    @GetMapping("/clinic")
    public ResponseEntity<List<Clinic>> getAllClinics() {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(clinicServiceImplJpa.getAllClinics());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/clinic/{clinicID}")
    public ResponseEntity<Clinic> getClinicById(@PathVariable("clinicID") int clinicId) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(clinicServiceImplJpa.getClinicById(clinicId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/clinic")
    public ResponseEntity<Integer> addClinic(@RequestBody Clinic clinic) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(clinicServiceImplJpa.addClinic(clinic));
        } catch (ClinicAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/clinic/{clinicID}")
    public ResponseEntity<Void> updateClinic(@PathVariable("clinicID") int clinicId, @RequestBody Clinic clinic) {
        try {
            clinic.setClinicId(clinicId);
            clinicServiceImplJpa.updateClinic(clinic);
            return ResponseEntity.status(HttpStatus.OK).build();
        } catch (ClinicAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/clinic/{clinicID}")
    public ResponseEntity<Void> deleteClinic(@PathVariable("clinicID") int clinicId) {
        try {
            clinicServiceImplJpa.deleteClinic(clinicId);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/clinic/location/{location}")
    public ResponseEntity<List<Clinic>> getAllClinicByLocation(@PathVariable("location") String location) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(clinicServiceImplJpa.getAllClinicByLocation(location));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/clinic/doctor/{doctorId}")
    public ResponseEntity<List<Clinic>> getAllClinicByDoctorId(@PathVariable("doctorId") int doctorId) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(clinicServiceImplJpa.getAllClinicByDoctorId(doctorId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}