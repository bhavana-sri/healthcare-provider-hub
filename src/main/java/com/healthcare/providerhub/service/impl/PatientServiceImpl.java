package com.healthcare.providerhub.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthcare.providerhub.dto.PatientDTO;
import com.healthcare.providerhub.entity.Patient;
import com.healthcare.providerhub.repository.PatientRepo;
import com.healthcare.providerhub.service.PatientService;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepo patientRepository;

    @Override
    public Patient addPatient(PatientDTO dto) {

        Patient patient = new Patient();

        patient.setPatientName(dto.getPatientName());
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setPhoneNumber(dto.getPhoneNumber());
        patient.setInsuranceId(dto.getInsuranceId());

        return patientRepository.save(patient);
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
}