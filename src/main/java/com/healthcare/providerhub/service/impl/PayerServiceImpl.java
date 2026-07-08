package com.healthcare.providerhub.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthcare.providerhub.dto.PayerDTO;
import com.healthcare.providerhub.entity.Payer;
import com.healthcare.providerhub.repository.PayerRepo;
import com.healthcare.providerhub.service.PayerService;

@Service
public class PayerServiceImpl implements PayerService {

    @Autowired
    private PayerRepo payerRepo;

    @Override
    public Payer addPayer(PayerDTO dto) {

        Payer payer = new Payer();

        payer.setPayerName(dto.getPayerName());
        payer.setInsurancePlan(dto.getInsurancePlan());
        payer.setContactNumber(dto.getContactNumber());
        payer.setEmail(dto.getEmail());

        return payerRepo.save(payer);
    }

    @Override
    public List<Payer> getAllPayers() {
        return payerRepo.findAll();
    }
}