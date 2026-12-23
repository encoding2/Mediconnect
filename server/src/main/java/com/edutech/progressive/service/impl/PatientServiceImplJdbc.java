package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;

import com.edutech.progressive.dao.PatientDAO;
import com.edutech.progressive.entity.Patient;
import com.edutech.progressive.service.PatientService;

public class PatientServiceImplJdbc implements PatientService {

    private PatientDAO patientDAO;

    public PatientServiceImplJdbc(PatientDAO patientDAO) {
        this.patientDAO = patientDAO;
    }

    @Override
    public List<Patient> getAllPatients() throws Exception {
        try {
            return patientDAO.getAllPatients();
        } catch (SQLException e) {
            throw new Exception("Failed to retrieve patients: " + e.getMessage(), e);
        }
    }

    @Override
    public Integer addPatient(Patient patient) throws Exception {
        try {
            return patientDAO.addPatient(patient);
        } catch (SQLException e) {
            throw new Exception("Failed to add patient " + patient.getFullName() + ": " + e.getMessage(), e);
        }
    }

    @Override
    public List<Patient> getAllPatientSortedByName() throws Exception {
        try {
            List<Patient> patients = patientDAO.getAllPatients();
            patients.sort(Comparator.comparing(Patient::getFullName));
            return patients;
        } catch (SQLException e) {
            throw new Exception("Failed to retrieve sorted patients: " + e.getMessage(), e);
        }
    }

    @Override
    public void updatePatient(Patient patient) throws Exception {
        try {
            patientDAO.updatePatient(patient);
        } catch (SQLException e) {
            throw new Exception("Failed to update patient with ID " + patient.getPatientId() + ": " + e.getMessage(), e);
        }
    }

    @Override
    public void deletePatient(int patientId) throws Exception {
        try {
            patientDAO.deletePatient(patientId);
        } catch (SQLException e) {
            throw new Exception("Failed to delete patient with ID " + patientId + ": " + e.getMessage(), e);
        }
    }

    @Override
    public Patient getPatientById(int patientId) throws Exception {
        try {
            return patientDAO.getPatientById(patientId);
        } catch (SQLException e) {
            throw new Exception("Failed to retrieve patient with ID " + patientId + ": " + e.getMessage(), e);
        }
    }
}