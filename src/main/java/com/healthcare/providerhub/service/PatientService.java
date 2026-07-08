package com.healthcare.providerhub.service;

import java.util.List;

import com.healthcare.providerhub.dto.PatientDTO;
import com.healthcare.providerhub.entity.Patient;

public interface PatientService {

    Patient addPatient(PatientDTO patientDTO);

    List<Patient> getAllPatients();
}