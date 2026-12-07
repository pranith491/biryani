package com.bickynani.restaurant.dto;
import jakarta.validation.constraints.*;
public record AuthRequest(String name,@NotBlank @Email String email,@NotBlank @Size(min=6) String password){}