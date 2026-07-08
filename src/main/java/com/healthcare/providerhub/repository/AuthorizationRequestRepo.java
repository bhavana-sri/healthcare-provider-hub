package com.healthcare.providerhub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.healthcare.providerhub.entity.AuthorizationRequest;

public interface AuthorizationRequestRepo extends JpaRepository<AuthorizationRequest, Long> {

}