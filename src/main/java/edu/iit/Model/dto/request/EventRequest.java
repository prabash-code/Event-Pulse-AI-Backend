package edu.iit.Model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventRequest {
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
