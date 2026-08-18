package com.myevent.eventbooking.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Future;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

import java.time.LocalDateTime;


@Entity
@Getter
@Setter
@Table(name = "events")
public class Event {
    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    @NotBlank(message = "Name is mandatory")
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    @NotBlank(message = "Venue is mandatory")
    private String venue;

    @Column(nullable = false)
    @Future(message = "Start Time must be in the future")
    @NotNull(message = "Start Time cannot be null")
    private LocalDateTime startTime;

    @Column(nullable = false)
    @NotNull(message = "Capacity is mandatory")
    @Positive(message = "Capacity must be positive")
    private Integer capacity;

    @Column(nullable = false,scale = 2,precision = 8)
    @NotNull(message = "Price is mandatory")
    @PositiveOrZero(message = "Price cannot be negative")
    private BigDecimal price;

}
