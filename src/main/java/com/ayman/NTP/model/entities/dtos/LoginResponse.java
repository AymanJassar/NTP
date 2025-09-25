package com.ayman.NTP.model.entities.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minidev.json.annotate.JsonIgnore;

import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse
{
    private boolean success;
    private String message;
    @JsonIgnore
    private UUID userId;
    private String name;
    private String phoneNumber;
    private String token;
}
