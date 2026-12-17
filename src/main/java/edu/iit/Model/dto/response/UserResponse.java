package edu.iit.Model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class UserResponse {
    private String userId;
    private String email;
    private String password;
    private String role;
    private String[] interests;
    private Long userLon;
    private Long userLat;
}
