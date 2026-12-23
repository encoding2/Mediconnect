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

import com.edutech.progressive.dto.DoctorDTO;
import com.edutech.progressive.entity.Doctor;
import com.edutech.progressive.exception.DoctorAlreadyExistsException;
import com.edutech.progressive.service.impl.DoctorServiceImplJpa;

@RestController
public class DoctorController {

    @Autowired
    private DoctorServiceImplJpa doctorServiceImplJpa;

    private Doctor toEntity(DoctorDTO dto) {
        Doctor doctor = new Doctor();
        doctor.setDoctorId(dto.getDoctorId());
        doctor.setFullName(dto.getFullName());
        doctor.setSpecialty(dto.getSpecialty());
        doctor.setContactNumber(dto.getContactNumber());
        doctor.setEmail(dto.getEmail());
        doctor.setYearsOfExperience(dto.getYearsOfExperience() == null ? 0 : dto.getYearsOfExperience());
        return doctor;
    }

    @GetMapping("/doctor")
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(doctorServiceImplJpa.getAllDoctors());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/doctor/{doctorID}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable("doctorID") int doctorId) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(doctorServiceImplJpa.getDoctorById(doctorId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/doctor")
    public ResponseEntity<Integer> addDoctor(@RequestBody DoctorDTO doctorDTO) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(doctorServiceImplJpa.addDoctor(toEntity(doctorDTO)));
        } catch (DoctorAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/doctor/{doctorID}")
    public ResponseEntity<Void> updateDoctor(@PathVariable("doctorID") int doctorId,
                                             @RequestBody DoctorDTO doctorDTO) {
        try {
            Doctor doctor = toEntity(doctorDTO);
            doctor.setDoctorId(doctorId);
            doctorServiceImplJpa.updateDoctor(doctor);
            return ResponseEntity.status(HttpStatus.OK).build();
        } catch (DoctorAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/doctor/{doctorID}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable("doctorID") int doctorId) {
        try {
            doctorServiceImplJpa.deleteDoctor(doctorId);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/doctor/experience")
    public ResponseEntity<List<Doctor>> getDoctorSortedByExperience() {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(doctorServiceImplJpa.getDoctorSortedByExperience());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}