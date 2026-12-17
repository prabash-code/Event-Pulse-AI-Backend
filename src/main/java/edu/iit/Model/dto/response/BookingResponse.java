package edu.iit.Model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookingResponse {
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
