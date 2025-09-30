package com.ayman.NTP.controllers;
import com.ayman.NTP.model.entities.ReportStatus;
import com.ayman.NTP.model.entities.dtos.MakeReportRequest;
import com.ayman.NTP.model.entities.dtos.ReportDto;
import com.ayman.NTP.model.entities.dtos.UpdateReportRequest;
import com.ayman.NTP.services.ReportService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("reports")
public class ReportController {
    private final ReportService reportService;

    @GetMapping
    public ResponseEntity<List<ReportDto>> getAllReports() {
        List<ReportDto> reports = reportService.findAllReports();
        return ResponseEntity.ok(reports);
    }

    @GetMapping("/{reportId}")
    public ResponseEntity<ReportDto> getReport(@PathVariable UUID reportId) {
        ReportDto report = reportService.getReport(reportId);
        return ResponseEntity.ok(report);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ReportDto>> getReportsByUser(@PathVariable UUID userId) {
        List<ReportDto> reports = reportService.getReportsByUser(userId);
        return ResponseEntity.ok(reports);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ReportDto>> getReportsByStatus(@PathVariable ReportStatus status) {
        List<ReportDto> reports = reportService.getReportsByStatus(status);
        return ResponseEntity.ok(reports);
    }

    @PostMapping("/createReport")
    public ResponseEntity<ReportDto> createReport( @Valid @RequestBody MakeReportRequest request)
    {
        ReportDto report = reportService.createReport(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(report);


    }

    @PatchMapping("/updateReportStatus/{reportId}")
    public ResponseEntity<ReportDto> updateReportStatus(@Valid @RequestBody UpdateReportRequest request)
    {
        ReportDto report = reportService.updateReportStatus(request);
        return ResponseEntity.ok(report);
    }

    @DeleteMapping("/{reportId}")
    public ResponseEntity<Void> deleteReport(@PathVariable UUID reportId) {
        reportService.deleteReport(reportId);
        return ResponseEntity.noContent().build();
    }
}
