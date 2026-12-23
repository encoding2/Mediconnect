package com.edutech.progressive.service.impl;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Doctor;
import com.edutech.progressive.exception.DoctorAlreadyExistsException;
import com.edutech.progressive.repository.ClinicRepository;
import com.edutech.progressive.repository.DoctorRepository;
import com.edutech.progressive.service.DoctorService;

@Service
public class DoctorServiceImplJpa implements DoctorService {

    private DoctorRepository doctorRepository;

    @Autowired
    private ClinicRepository clinicRepository;

    @Autowired
    public DoctorServiceImplJpa(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @Override
    public Integer addDoctor(Doctor doctor) {
        if (doctorRepository.findByEmail(doctor.getEmail()) != null) {
            throw new DoctorAlreadyExistsException("Doctor already exists with email: " + doctor.getEmail());
        }
        return doctorRepository.save(doctor).getDoctorId();
    }

    @Override
    public List<Doctor> getDoctorSortedByExperience() {
        List<Doctor> doctors = doctorRepository.findAll();
        doctors.sort(Comparator.comparingInt(Doctor::getYearsOfExperience));
        return doctors;
    }

    @Override
    public void updateDoctor(Doctor doctor) {
        Doctor existing = doctorRepository.findByEmail(doctor.getEmail());
        if (existing != null && existing.getDoctorId() != doctor.getDoctorId()) {
            throw new DoctorAlreadyExistsException("Doctor already exists with email: " + doctor.getEmail());
        }
        doctorRepository.save(doctor);
    }

    @Override
    public void deleteDoctor(int doctorId) {
        clinicRepository.deleteByDoctorId(doctorId);
        if (doctorRepository.existsById(doctorId)) {
            doctorRepository.deleteById(doctorId);
        }
    }

    @Override
    public Doctor getDoctorById(int doctorId) {
        return doctorRepository.findByDoctorId(doctorId);
    }
}