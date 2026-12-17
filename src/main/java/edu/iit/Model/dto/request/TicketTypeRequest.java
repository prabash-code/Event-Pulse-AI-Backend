package edu.iit.Model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class TicketTypeRequest {
    private String ticketId;
    private String name;
    private  double price;
    private int capacity;
    private boolean available;
}
