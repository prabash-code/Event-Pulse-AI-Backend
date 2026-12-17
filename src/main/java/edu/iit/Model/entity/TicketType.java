package edu.iit.Model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class TicketType {
    @Id
    private String ticketId;
    private String name;
    private  double price;
    private int capacity;
    private boolean available;
}
