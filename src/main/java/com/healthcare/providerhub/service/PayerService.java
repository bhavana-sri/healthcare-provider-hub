package com.healthcare.providerhub.service;

import java.util.List;

import com.healthcare.providerhub.dto.PayerDTO;
import com.healthcare.providerhub.entity.Payer;

public interface PayerService {

    Payer addPayer(PayerDTO payerDTO);

    List<Payer> getAllPayers();
}