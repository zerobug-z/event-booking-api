package com.myevent.eventbooking.dto;


import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EventRequest(@NotBlank(message = "Name is mandatory") @Size(max = 255, message = "Size must be between 0 and 255") String name,@Size(max = 500, message = "Size must be between 0 and 500")  String description,
                           @NotBlank(message = "Venue is mandatory")@Size(max = 255, message = "Size must be between 0 and 255") String venue,
                           @Future(message = "Start Time must be in the future")
                           @NotNull(message = "Start Time cannot be null") LocalDateTime startTime,
                           @NotNull(message = "Capacity is mandatory")
                           @Positive(message = "Capacity must be positive") Integer capacity,
                           @NotNull(message = "Price is mandatory")
                           @PositiveOrZero(message = "Price cannot be negative") BigDecimal price) {

}
