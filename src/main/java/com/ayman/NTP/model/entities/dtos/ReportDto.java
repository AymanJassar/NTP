package com.ayman.NTP.model.entities.dtos;

import com.ayman.NTP.model.entities.ReportStatus;
import com.ayman.NTP.model.entities.ReportType;
import lombok.Data;
@Data
public class ReportDto
{
    private ReportStatus status;
    private ReportType type;
    private String note;
    private String carDetails;
}
