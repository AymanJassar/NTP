package com.ayman.NTP.mappers;

import com.ayman.NTP.model.entities.Report;
import com.ayman.NTP.model.entities.dtos.MakeReportRequest;
import com.ayman.NTP.model.entities.dtos.ReportDto;
import com.ayman.NTP.model.entities.dtos.UpdateReportRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReportMapper {

    ReportDto toDto(Report report);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Report toEntity(MakeReportRequest request);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Report toEntity(UpdateReportRequest request);
}
