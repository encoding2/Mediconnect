package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.List;

import com.edutech.progressive.dao.ClinicDAO;
import com.edutech.progressive.entity.Clinic;
import com.edutech.progressive.service.ClinicService;

public class ClinicServiceImplJdbc implements ClinicService {

    private final ClinicDAO clinicDAO;

    public ClinicServiceImplJdbc(ClinicDAO clinicDAO) {
        this.clinicDAO = clinicDAO;
    }

    @Override
    public List<Clinic> getAllClinics() throws Exception {
        try {
            return clinicDAO.getAllClinics();
        } catch (SQLException e) {
            throw new Exception("Failed to retrieve clinics: " + e.getMessage(), e);
        }
    }

    @Override
    public Clinic getClinicById(int clinicId) throws Exception {
        try {
            return clinicDAO.getClinicById(clinicId);
        } catch (SQLException e) {
            throw new Exception("Failed to retrieve clinic with ID " + clinicId + ": " + e.getMessage(), e);
        }
    }

    @Override
    public Integer addClinic(Clinic clinic) throws Exception {
        try {
            return clinicDAO.addClinic(clinic);
        } catch (SQLException e) {
            throw new Exception("Failed to add clinic " + clinic.getClinicName() + ": " + e.getMessage(), e);
        }
    }

    @Override
    public void updateClinic(Clinic clinic) throws Exception {
        try {
            clinicDAO.updateClinic(clinic);
        } catch (SQLException e) {
            throw new Exception("Failed to update clinic with ID " + clinic.getClinicId() + ": " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteClinic(int clinicId) throws Exception {
        try {
            clinicDAO.deleteClinic(clinicId);
        } catch (SQLException e) {
            throw new Exception("Failed to delete clinic with ID " + clinicId + ": " + e.getMessage(), e);
        }
    }
}