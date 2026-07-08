package com.healthcare.providerhub.controller;

import com.healthcare.providerhub.dto.AuthorizationRequestDTO;
import com.healthcare.providerhub.entity.AuthorizationRequest;
import com.healthcare.providerhub.service.AuthorizationRequestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authorization")
public class AuthorizationRequestController {

    private final AuthorizationRequestService service;

    public AuthorizationRequestController(AuthorizationRequestService service) {
        this.service = service;
    }

    @PostMapping
    public AuthorizationRequest createRequest(@RequestBody AuthorizationRequestDTO dto) {
        return service.createRequest(dto);
    }

    @GetMapping
    public List<AuthorizationRequest> getAllRequests() {
        return service.getAllRequests();
    }
}