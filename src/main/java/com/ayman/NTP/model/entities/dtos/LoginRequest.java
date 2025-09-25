package com.ayman.NTP.model.entities.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest
{
    @NotBlank(message = "Phone Number is Must")
    private String phoneNumber;
    @NotBlank (message = "Password is Must")
    private String password;
}
