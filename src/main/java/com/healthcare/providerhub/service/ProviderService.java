package com.healthcare.providerhub.service;

import java.util.List;

import com.healthcare.providerhub.dto.ProviderDTO;
import com.healthcare.providerhub.entity.Provider;

public interface ProviderService {

    Provider addProvider(ProviderDTO providerDTO);

    List<Provider> getAllProviders();
}