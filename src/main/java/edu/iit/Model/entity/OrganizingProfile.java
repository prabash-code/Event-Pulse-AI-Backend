package edu.iit.Model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class OrganizingProfile {
    @Id
    private String organizerId;
    private String organizerName;
    private boolean verified;
}
