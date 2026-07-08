package com.healthcare.providerhub.entity;

import jakarta.persistence.*;

@Entity
public class Provider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long providerId;

    private String providerName;

    private String hospitalName;

    private String specialization;

    private String contactNumber;

    public Provider() {
    }

    public Provider(Long providerId, String providerName, String hospitalName,
                    String specialization, String contactNumber) {
        this.providerId = providerId;
        this.providerName = providerName;
        this.hospitalName = hospitalName;
        this.specialization = specialization;
        this.contactNumber = contactNumber;
    }

    public Long getProviderId() {
        return providerId;
    }

    public void setProviderId(Long providerId) {
        this.providerId = providerId;
    }

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
}