package com.edutech.progressive.service.impl;

import com.edutech.progressive.repository.BillingRepository;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Patient;
import com.edutech.progressive.exception.PatientAlreadyExistsException;
import com.edutech.progressive.exception.PatientNotFoundException;
import com.edutech.progressive.repository.PatientRepository;
import com.edutech.progressive.service.PatientService;

@Service
public class PatientServiceImplJpa implements PatientService {

    private PatientRepository patientRepository;

    @Autowired
    public PatientServiceImplJpa(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public List<Patient> getAllPatients() throws Exception {
        return patientRepository.findAll();
    }

    @Override
    public Integer addPatient(Patient patient) throws Exception {
        if (patientRepository.findByEmail(patient.getEmail()) != null) {
            throw new PatientAlreadyExistsException(
                    "Patient already exists with email: " + patient.getEmail());
        }
        return patientRepository.save(patient).getPatientId();
    }

    @Override
    public List<Patient> getAllPatientSortedByName() throws Exception {
        List<Patient> patients = patientRepository.findAll();
        patients.sort(Comparator.comparing(Patient::getFullName));
        return patients;
    }

    @Override
    public void updatePatient(Patient patient) throws Exception {
        Patient existing = patientRepository.findByEmail(patient.getEmail());
        if (existing != null && existing.getPatientId() != patient.getPatientId()) {
            throw new PatientAlreadyExistsException(
                    "Patient already exists with email: " + patient.getEmail());
        }
        patientRepository.save(patient);
    }


    @Autowired
    private BillingRepository billingRepository;

    @Override
    public void deletePatient(int patientId) throws Exception {
        billingRepository.deleteByPatientId(patientId); // remove billing children first
        patientRepository.deleteById(patientId);
    }

    @Override
    public Patient getPatientById(int patientId) throws Exception {
        Patient patient = patientRepository.findByPatientId(patientId);
        if (patient == null) {
            throw new PatientNotFoundException("Patient not found with id: " + patientId);
        }
        return patient;
    }
}