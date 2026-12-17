package edu.iit.Model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class EventResponse {
    private String eventId;
    private  String title;
    private String description;
    private String category;
    private LocalTime startTime;
    private String venue;
    private Long lat;
    private Long  lon;
    private double basePrice;
    private String status;
}
