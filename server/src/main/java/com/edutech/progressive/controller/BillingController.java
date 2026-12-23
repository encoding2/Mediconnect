package com.edutech.progressive.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.edutech.progressive.entity.Billing;
import com.edutech.progressive.service.impl.BillingServiceImpl;

@RestController
public class BillingController {

    @Autowired
    private BillingServiceImpl billingService;

    @GetMapping("/billing")
    public ResponseEntity<List<Billing>> getAllBills() {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(billingService.getAllBills());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/billing")
    public ResponseEntity<Integer> createBill(@RequestBody Billing billing) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(billingService.createBill(billing));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/billing/{billingID}")
    public ResponseEntity<Void> deleteBill(@PathVariable("billingID") int billingId) {
        try {
            billingService.deleteBill(billingId);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (EmptyResultDataAccessException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/billing/{billingID}")
    public ResponseEntity<Billing> getBillById(@PathVariable("billingID") int billingId) {
        try {
            Billing billing = billingService.getBillById(billingId);
            if (billing == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
            return ResponseEntity.status(HttpStatus.OK).body(billing);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/billing/patient/{patientID}")
    public ResponseEntity<List<Billing>> getBillsByPatient(@PathVariable("patientID") int patientId) {
        try {
            List<Billing> bills = billingService.getBillsByPatient(patientId);
            if (bills == null || bills.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
            return ResponseEntity.status(HttpStatus.OK).body(bills);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}