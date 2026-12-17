package edu.iit.Model.entity;

import jakarta.persistence.Entity;

@Entity
public class Ticket {
    private String ticketId;
    private String qrToken;
    private String status;
}
