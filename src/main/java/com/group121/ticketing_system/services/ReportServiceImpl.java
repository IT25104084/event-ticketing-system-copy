package com.group121.ticketing_system.services;

import com.group121.ticketing_system.model.Report;
import com.group121.ticketing_system.repository.ReportDAO;
import com.group121.ticketing_system.util.FileUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private ReportDAO reportDAO;

    @Autowired
    private FileUtil fileUtil;

    @Override
    public Report createReport(Report report) {

        if (report.getReportId() == null || report.getReportId().isEmpty()) {
            report.setReportId(fileUtil.generateId());
        }

        if (report.getGeneratedAt() == null || report.getGeneratedAt().isEmpty()) {
            report.setGeneratedAt(fileUtil.getCurrentDateTime());
        }

        if (report.getStatus() == null || report.getStatus().isEmpty()) {
            report.setStatus("ACTIVE");
        }

        reportDAO.save(report);
        return report;
    }

    @Override
    public List<Report> getAllReports() {
        return reportDAO.findAll();
    }

    @Override
    public List<Report> getActiveReports() {
        return reportDAO.findActive();
    }

    @Override
    public List<Report> getReportsByType(String reportType) {
        return reportDAO.findByType(reportType);
    }

    @Override
    public Report getReportById(String reportId) {
        return reportDAO.findById(reportId);
    }

    @Override
    public Report updateReport(String reportId, Report updatedReport) {

        Report existingReport = reportDAO.findById(reportId);

        if (existingReport == null) {
            return null;
        }

        updatedReport.setReportId(reportId);

        boolean updated = reportDAO.update(updatedReport);

        if (updated) {
            return updatedReport;
        }

        return null;
    }

    @Override
    public boolean updateTitle(String reportId, String newTitle) {

        Report report = reportDAO.findById(reportId);

        if (report == null) {
            return false;
        }

        report.setTitle(newTitle);
        return reportDAO.update(report);
    }

    @Override
    public boolean updateNotes(String reportId, String newNotes) {

        Report report = reportDAO.findById(reportId);

        if (report == null) {
            return false;
        }

        report.setNotes(newNotes);
        return reportDAO.update(report);
    }

    @Override
    public boolean archiveReport(String reportId) {
        return reportDAO.archive(reportId);
    }

    @Override
    public boolean deleteReport(String reportId) {
        return reportDAO.delete(reportId);
    }

    @Override
    public Map<String, Object> getDashboardStats() {

        Map<String, Object> stats = new LinkedHashMap<>();

        stats.put("totalReports", reportDAO.count());
        stats.put("bookingReports", reportDAO.countByType("BOOKING"));
        stats.put("eventReports", reportDAO.countByType("EVENT"));
        stats.put("revenueReports", reportDAO.countByType("REVENUE"));

        List<Report> recentReports = reportDAO.findActive()
                .stream()
                .limit(5)
                .collect(Collectors.toList());

        stats.put("recentReports", recentReports);

        return stats;
    }
}
