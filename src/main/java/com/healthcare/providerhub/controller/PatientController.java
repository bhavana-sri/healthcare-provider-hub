package com.healthcare.providerhub.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.healthcare.providerhub.dto.PatientDTO;
import com.healthcare.providerhub.entity.Patient;
import com.healthcare.providerhub.service.PatientService;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @PostMapping
    public Patient addPatient(@RequestBody PatientDTO patientDTO) {

        return patientService.addPatient(patientDTO);
    }

    @GetMapping
    public List<Patient> getAllPatients() {

        return patientService.getAllPatients();
    }
}