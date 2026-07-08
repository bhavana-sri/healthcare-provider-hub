package com.healthcare.providerhub.entity;

import jakarta.persistence.*;

@Entity
public class Payer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long payerId;

    private String payerName;

    private String insurancePlan;

    private String contactNumber;

    private String email;

    public Payer() {
    }

    public Payer(Long payerId, String payerName, String insurancePlan,
                 String contactNumber, String email) {
        this.payerId = payerId;
        this.payerName = payerName;
        this.insurancePlan = insurancePlan;
        this.contactNumber = contactNumber;
        this.email = email;
    }

    public Long getPayerId() {
        return payerId;
    }

    public void setPayerId(Long payerId) {
        this.payerId = payerId;
    }

    public String getPayerName() {
        return payerName;
    }

    public void setPayerName(String payerName) {
        this.payerName = payerName;
    }

    public String getInsurancePlan() {
        return insurancePlan;
    }

    public void setInsurancePlan(String insurancePlan) {
        this.insurancePlan = insurancePlan;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}