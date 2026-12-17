package edu.iit.Model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrganizerProfileRequest {
    private String organizerId;
    private String organizerName;
    private boolean verified;

}
