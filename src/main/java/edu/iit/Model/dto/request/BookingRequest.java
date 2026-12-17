package edu.iit.Model.dto.request;

import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class BookingRequest {
    @NotNull
    private String bookingId;

    @NotNull
    private  String status;

    @NotNull
    private LocalDateTime createdAt;

    @NotNull
    private LocalDateTime expiredAt;

    @NotNull
    private double totalAmount;
}
