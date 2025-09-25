package com.ayman.NTP.model.entities.dtos;

import jakarta.validation.constraints.*;
import lombok.Getter;

@Getter
public class RegisterUserRequest
{
    @NotBlank(message = "Name is required")
    @Size (max = 50 , message = "Name Must be less than 50 chars")
    private String name;

    @NotBlank (message = "Email is required")
    @Size (max = 15 , message = "Name Must be less than 15 chars")
    private String phoneNumber;

    @NotBlank (message = "Password is required")
    @Size (min = 3 , max = 26 , message = "Password Must be between 3 and 26")
    private String password;
}
