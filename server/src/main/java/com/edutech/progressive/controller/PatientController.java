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

import com.edutech.progressive.dto.PatientDTO;
import com.edutech.progressive.entity.Patient;
import com.edutech.progressive.exception.PatientAlreadyExistsException;
import com.edutech.progressive.exception.PatientNotFoundException;
import com.edutech.progressive.service.impl.PatientServiceImplArraylist;
import com.edutech.progressive.service.impl.PatientServiceImplJpa;

@RestController
public class PatientController {

    @Autowired
    private PatientServiceImplJpa patientServiceImplJpa;

    @Autowired
    private PatientServiceImplArraylist patientServiceImplArraylist;

    private Patient toEntity(PatientDTO dto) {
        Patient patient = new Patient();
        patient.setPatientId(dto.getPatientId());
        patient.setFullName(dto.getFullName());
        patient.setDateOfBirth(dto.getDateOfBirth());
        patient.setContactNumber(dto.getContactNumber());
        patient.setEmail(dto.getEmail());
        patient.setAddress(dto.getAddress());
        return patient;
    }

    @GetMapping("/patient")
    public ResponseEntity<List<Patient>> getAllPatients() {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(patientServiceImplJpa.getAllPatients());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/patient/{patientID}")
    public ResponseEntity<Patient> getPatientById(@PathVariable("patientID") int patientId) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(patientServiceImplJpa.getPatientById(patientId));
        } catch (PatientNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/patient")
    public ResponseEntity<Integer> addPatient(@RequestBody PatientDTO patientDTO) {
        try {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(patientServiceImplJpa.addPatient(toEntity(patientDTO)));
        } catch (PatientAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/patient/{patientID}")
    public ResponseEntity<Void> updatePatient(@PathVariable("patientID") int patientId,
                                              @RequestBody PatientDTO patientDTO) {
        try {
            Patient patient = toEntity(patientDTO);
            patient.setPatientId(patientId);
            patientServiceImplJpa.updatePatient(patient);
            return ResponseEntity.status(HttpStatus.OK).build();
        } catch (PatientAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/patient/{patientID}")
    public ResponseEntity<Void> deletePatient(@PathVariable("patientID") int patientId) {
        try {
            patientServiceImplJpa.deletePatient(patientId);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/patient/fromArrayList")
    public ResponseEntity<List<Patient>> getAllPatientFromArrayList() {
        return ResponseEntity.status(HttpStatus.OK).body(patientServiceImplArraylist.getAllPatients());
    }

    @PostMapping("/patient/toArrayList")
    public ResponseEntity<Integer> addPatientToArrayList(@RequestBody Patient patient) {
        return ResponseEntity.status(HttpStatus.CREATED).body(patientServiceImplArraylist.addPatient(patient));
    }

    @GetMapping("/patient/fromArrayList/sorted")
    public ResponseEntity<List<Patient>> getAllPatientSortedByNameFromArrayList() {
        return ResponseEntity.status(HttpStatus.OK).body(patientServiceImplArraylist.getAllPatientSortedByName());
    }
}