package com.healthcare.providerhub.service;

import com.healthcare.providerhub.dto.AuthorizationRequestDTO;
import com.healthcare.providerhub.entity.AuthorizationRequest;

import java.util.List;

public interface AuthorizationRequestService {

    AuthorizationRequest createRequest(AuthorizationRequestDTO dto);

    List<AuthorizationRequest> getAllRequests();
}