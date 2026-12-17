package edu.iit.Model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class User {
    @Id
    private String userId;
    private String email;
    private String password;
    private String role;
    private String[] interests;
    private Long userLon;
    private Long userLat;
}
