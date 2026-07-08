package com.healthcare.providerhub.service.impl;

import com.healthcare.providerhub.dto.AuthorizationRequestDTO;
import com.healthcare.providerhub.entity.*;
import com.healthcare.providerhub.repository.*;
import com.healthcare.providerhub.service.AuthorizationRequestService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorizationRequestServiceImpl implements AuthorizationRequestService {

    private final AuthorizationRequestRepo requestRepo;
    private final PatientRepo patientRepository;
    private final ProviderRepo providerRepository;
    private final PayerRepo payerRepository;

    public AuthorizationRequestServiceImpl(
            AuthorizationRequestRepo requestRepo,
            PatientRepo patientRepository,
            ProviderRepo providerRepository,
            PayerRepo payerRepository) {

        this.requestRepo = requestRepo;
        this.patientRepository = patientRepository;
        this.providerRepository = providerRepository;
        this.payerRepository = payerRepository;
    }

    @Override
    public AuthorizationRequest createRequest(AuthorizationRequestDTO dto) {

        AuthorizationRequest request = new AuthorizationRequest();

        request.setPatient(patientRepository.findById(dto.getPatientId()).orElseThrow());
        request.setProvider(providerRepository.findById(dto.getProviderId()).orElseThrow());
        request.setPayer(payerRepository.findById(dto.getPayerId()).orElseThrow());

        request.setTreatment(dto.getTreatment());
        request.setDiagnosis(dto.getDiagnosis());
        request.setEstimatedCost(dto.getEstimatedCost());

        request.setStatus("PENDING");

        return requestRepo.save(request);
    }

    @Override
    public List<AuthorizationRequest> getAllRequests() {
        return requestRepo.findAll();
    }
}