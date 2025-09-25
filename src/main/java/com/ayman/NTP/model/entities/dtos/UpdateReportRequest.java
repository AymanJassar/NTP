package com.ayman.NTP.model.entities.dtos;

import com.ayman.NTP.model.entities.ReportStatus;
import com.ayman.NTP.model.entities.ReportType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class UpdateReportRequest
{
    @NotNull(message = "Report ID is required")
    private UUID reportId;
    @NotNull(message = "Status is required")
    private ReportStatus status;
}
