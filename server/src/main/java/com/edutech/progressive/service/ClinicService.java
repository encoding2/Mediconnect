package com.edutech.progressive.service;

import java.util.Collections;
import java.util.List;

import com.edutech.progressive.entity.Clinic;

public interface ClinicService {

    List<Clinic> getAllClinics() throws Exception;

    Clinic getClinicById(int clinicId) throws Exception;

    Integer addClinic(Clinic clinic) throws Exception;

    void updateClinic(Clinic clinic) throws Exception;

    void deleteClinic(int clinicId) throws Exception;

    default List<Clinic> getAllClinicByLocation(String location) {
        return Collections.emptyList();
    }

    default List<Clinic> getAllClinicByDoctorId(int doctorId) {
        return Collections.emptyList();
    }
}
