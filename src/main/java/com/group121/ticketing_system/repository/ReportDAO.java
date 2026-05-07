package com.group121.ticketing_system.repository;

import com.group121.ticketing_system.model.BookingReport;
import com.group121.ticketing_system.model.EventReport;
import com.group121.ticketing_system.model.Report;
import com.group121.ticketing_system.model.RevenueReport;
import com.group121.ticketing_system.util.FileUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class ReportDAO {

    private static final String FILE_NAME = "reports.txt";

    @Autowired
    private FileUtil fileUtil;

    // CREATE
    public boolean save(Report report) {
        fileUtil.appendLine(FILE_NAME, report.toFileLine());
        return true;
    }

    // READ ALL
    public List<Report> findAll() {

        List<Report> reports = new ArrayList<>();

        List<String> lines = fileUtil.readLines(FILE_NAME);

        for (String line : lines) {
            Report report = parseLine(line);

            if (report != null) {
                reports.add(report);
            }
        }

        reports.sort(Comparator.comparing(Report::getGeneratedAt).reversed());

        return reports;
    }

    // READ BY ID
    public Report findById(String reportId) {

        for (Report report : findAll()) {
            if (report.getReportId().equals(reportId)) {
                return report;
            }
        }

        return null;
    }

    // READ BY TYPE
    public List<Report> findByType(String reportType) {

        List<Report> result = new ArrayList<>();

        for (Report report : findAll()) {
            if (report.getReportType().equalsIgnoreCase(reportType)) {
                result.add(report);
            }
        }

        return result;
    }

    // READ ACTIVE REPORTS
    public List<Report> findActive() {

        List<Report> result = new ArrayList<>();

        for (Report report : findAll()) {
            if ("ACTIVE".equalsIgnoreCase(report.getStatus())) {
                result.add(report);
            }
        }

        return result;
    }

    // UPDATE
    public boolean update(Report updatedReport) {

        List<Report> reports = findAll();
        boolean found = false;

        for (int i = 0; i < reports.size(); i++) {

            if (reports.get(i).getReportId().equals(updatedReport.getReportId())) {
                reports.set(i, updatedReport);
                found = true;
                break;
            }
        }

        if (found) {
            writeAll(reports);
        }

        return found;
    }

    // DELETE
    public boolean delete(String reportId) {

        List<Report> reports = findAll();

        boolean removed = reports.removeIf(
                report -> report.getReportId().equals(reportId)
        );

        if (removed) {
            writeAll(reports);
        }

        return removed;
    }

    // ARCHIVE
    public boolean archive(String reportId) {

        List<Report> reports = findAll();
        boolean found = false;

        for (Report report : reports) {

            if (report.getReportId().equals(reportId)) {
                report.setStatus("ARCHIVED");
                found = true;
                break;
            }
        }

        if (found) {
            writeAll(reports);
        }

        return found;
    }

    // COUNT ALL REPORTS
    public long count() {
        return findAll().size();
    }

    // COUNT BY TYPE
    public long countByType(String reportType) {
        return findByType(reportType).size();
    }

    // WRITE ALL REPORTS BACK TO FILE
    private void writeAll(List<Report> reports) {

        List<String> lines = reports.stream()
                .map(Report::toFileLine)
                .collect(Collectors.toList());

        fileUtil.writeLines(FILE_NAME, lines);
    }

    // CONVERT FILE LINE TO OBJECT
    private Report parseLine(String line) {

        String[] parts = line.split("\\|", -1);

        if (parts.length < 15) {
            return null;
        }

        String type = parts[0].toUpperCase();

        switch (type) {

            case "BOOKING":
                return BookingReport.fromParts(parts);

            case "EVENT":
                return EventReport.fromParts(parts);

            case "REVENUE":
                return RevenueReport.fromParts(parts);

            default:
                return null;
        }
    }
}
