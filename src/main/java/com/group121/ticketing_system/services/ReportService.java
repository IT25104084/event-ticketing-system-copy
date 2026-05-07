package com.group121.ticketing_system.services;
import com.group121.ticketing_system.model.Report;
import java.util.List;
import java.util.Map;

public interface ReportService {

    Report createReport(Report report);

    List<Report> getAllReports();
    List<Report> getActiveReports();
    List<Report> getReportsByType(String reportType);
    Report getReportById(String reportId);

    Report updateReport(String reportId, Report updatedReport);

    boolean updateTitle(String reportId, String newTitle);
    boolean updateNotes(String reportId, String newNotes);
    boolean archiveReport(String reportId);

    boolean deleteReport(String reportId);

    Map<String, Object> getDashboardStats();
}

