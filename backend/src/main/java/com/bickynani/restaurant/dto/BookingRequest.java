package com.bickynani.restaurant.dto;
import jakarta.validation.constraints.*;import java.time.LocalDate;
public record BookingRequest(@NotBlank String dishName,@NotNull @Min(1) @Max(20) Integer quantity,@NotNull @Min(1) Integer unitPrice,@NotNull @FutureOrPresent LocalDate bookingDate,@NotBlank String pickupTime,String notes){}