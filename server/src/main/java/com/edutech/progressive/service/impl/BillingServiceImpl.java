package com.edutech.progressive.service.impl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Billing;
import com.edutech.progressive.repository.BillingRepository;
import com.edutech.progressive.service.BillingService;

@Service
public class BillingServiceImpl implements BillingService {

    @Autowired
    private BillingRepository billingRepository;

    @Override
    public List<Billing> getAllBills() {
        return billingRepository.findAll();
    }

    @Override
    public Integer createBill(Billing billing) {
        return billingRepository.save(billing).getBillingId();
    }

    @Override
    public void deleteBill(int billingId) {
        billingRepository.deleteById(billingId);
    }

    @Override
    public Billing getBillById(int billingId) {
        return billingRepository.findById(billingId).orElse(null);
    }

    @Override
    public List<Billing> getBillsByPatient(int patientId) {
        return billingRepository.findByPatientPatientId(patientId);
    }
}