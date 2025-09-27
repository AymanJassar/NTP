package com.ayman.NTP.services;

import com.ayman.NTP.exception.ReportNotFoundException;
import com.ayman.NTP.exception.UserNotFoundException;
import com.ayman.NTP.mappers.ReportMapper;
import com.ayman.NTP.model.entities.Report;
import com.ayman.NTP.model.entities.ReportStatus;
import com.ayman.NTP.model.entities.User;
import com.ayman.NTP.model.entities.dtos.MakeReportRequest;
import com.ayman.NTP.model.entities.dtos.ReportDto;
import com.ayman.NTP.model.entities.dtos.UpdateReportRequest;
import com.ayman.NTP.repositories.ReportRepository;
import com.ayman.NTP.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ReportService {
    private final ReportRepository reportRepository;
    private final UserRepository userRepository;
    private final ReportMapper reportMapper;

    public List<ReportDto> findAllReports() {
        return reportRepository.findAll()
                .stream()
                .map(reportMapper::toDto)
                .toList();
    }

    public ReportDto getReport(UUID reportId) {
        Report report = reportRepository.findById(reportId)
                .orElseThrow(ReportNotFoundException::new);
        return reportMapper.toDto(report);
    }

    public List<ReportDto> getReportsByUser(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);
        return reportRepository.findByUser(user)
                .stream()
                .map(reportMapper::toDto)
                .toList();
    }

    public List<ReportDto> getReportsByStatus(ReportStatus status) {
        return reportRepository.findByStatus(status)
                .stream()
                .map(reportMapper::toDto)
                .toList();
    }

    public ReportDto createReport(MakeReportRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(UserNotFoundException::new);
        
        Report report = reportMapper.toEntity(request);
        report.setUser(user);
        report.setStatus(ReportStatus.UNDER_REVIEW); // Default status for new reports
        
        Report savedReport = reportRepository.save(report);
        return reportMapper.toDto(savedReport);
    }

    @Transactional
    public ReportDto updateReportStatus(UpdateReportRequest request)
    {
        Report report = reportRepository.findById(request.getReportId()).orElseThrow(ReportNotFoundException::new);
        
        report.setStatus(request.getStatus());
        Report updatedReport = reportRepository.save(report);
        return reportMapper.toDto(updatedReport);
    }

    @Transactional
    public void deleteReport(UUID reportId) {
        Report report = reportRepository.findById(reportId)
                .orElseThrow(ReportNotFoundException::new);
        reportRepository.delete(report);
    }
}
