package com.healthcare.providerhub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.healthcare.providerhub.entity.Payer;

@Repository
public interface PayerRepo extends JpaRepository<Payer, Long> {

}