package com.healthcare.providerhub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.healthcare.providerhub.entity.Provider;

@Repository
public interface ProviderRepo extends JpaRepository<Provider, Long> {

}