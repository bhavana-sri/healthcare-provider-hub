package com.healthcare.providerhub.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthcare.providerhub.dto.ProviderDTO;
import com.healthcare.providerhub.entity.Provider;
import com.healthcare.providerhub.repository.ProviderRepo;
import com.healthcare.providerhub.service.ProviderService;

@Service
public class ProviderServiceImpl implements ProviderService {

    @Autowired
    private ProviderRepo ProviderRepo;

    @Override
    public Provider addProvider(ProviderDTO dto) {

        Provider provider = new Provider();

        provider.setProviderName(dto.getProviderName());
        provider.setHospitalName(dto.getHospitalName());
        provider.setSpecialization(dto.getSpecialization());
        provider.setContactNumber(dto.getContactNumber());

        return ProviderRepo.save(provider);
    }

    @Override
    public List<Provider> getAllProviders() {
        return ProviderRepo.findAll();
    }
}