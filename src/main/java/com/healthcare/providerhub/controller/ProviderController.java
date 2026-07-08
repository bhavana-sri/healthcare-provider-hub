package com.healthcare.providerhub.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.healthcare.providerhub.dto.ProviderDTO;
import com.healthcare.providerhub.entity.Provider;
import com.healthcare.providerhub.service.ProviderService;

@RestController
@RequestMapping("/providers")
public class ProviderController {

    @Autowired
    private ProviderService providerService;

    @PostMapping
    public Provider addProvider(@RequestBody ProviderDTO providerDTO) {
        return providerService.addProvider(providerDTO);
    }

    @GetMapping
    public List<Provider> getAllProviders() {
        return providerService.getAllProviders();
    }
}