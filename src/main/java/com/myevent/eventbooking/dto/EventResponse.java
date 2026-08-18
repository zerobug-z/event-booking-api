package com.myevent.eventbooking.dto;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EventResponse(Long id, String name,String description,String venue, LocalDateTime startTime, Integer capacity, BigDecimal price,Integer availableSeats) {
}
