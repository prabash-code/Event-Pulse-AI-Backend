package edu.iit.Model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Payment {
    @Id
    private String paymentId;
    private double amount;
    private String status;
    private String providerRef;
}
