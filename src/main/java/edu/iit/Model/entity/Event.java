package edu.iit.Model.entity;

import jakarta.persistence.Entity;

import java.time.LocalDateTime;

@Entity
public class Event {
    private String eventId;
    private String title;
    private String description;
    private String category;
    private LocalDateTime startTime;
    private String venue;
    private Long lon;
    private Long lat;
    private double basePrice;
    private String status;

}
