package com.group121.ticketing_system.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.group121.ticketing_system.model.Report;
import com.group121.ticketing_system.service.ReportService;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @PostMapping
    public Report createReport(@RequestBody Report report) {
        return reportService.createReport(report);
    }

    @GetMapping
    public List<Report> getAllReports() {
        return reportService.getAllReports();
    }

    @GetMapping("/{id}")
    public Report getReportById(@PathVariable String id) {
        return reportService.getReportById(id);
    }

    @PutMapping("/{id}")
    public Report updateReport(@PathVariable String id, @RequestBody Report report) {
        return reportService.updateReport(id, report);
    }

    @DeleteMapping("/{id}")
    public String deleteReport(@PathVariable String id) {
        return reportService.deleteReport(id);
    }
}