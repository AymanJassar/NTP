package com.ayman.NTP.model.entities.dtos;

import com.ayman.NTP.model.entities.ReportType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class MakeReportRequest
{
    @NotNull(message = "User ID")
    private UUID userId;
    @NotNull(message = "ReportType is required")
    private ReportType type;
    @NotNull(message = "Provid Car Numbers")
    private String carDetails;
    private String note;
}
