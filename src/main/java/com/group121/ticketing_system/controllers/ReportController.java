package com.group121.ticketing_system.controllers;

import com.group121.ticketing_system.model.Report;
import com.group121.ticketing_system.services.ReportService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Map<String, Object> stats = reportService.getDashboardStats();
        model.addAllAttributes(stats);
        model.addAttribute("pageTitle", "Analytics Dashboard");
        return "dashboard";
    }

    @GetMapping({"", "/"})
    public String root() {
        return "redirect:/reports/dashboard";
    }

    @GetMapping("/list")
    public String listReports(Model model) {
        List<Report> reports = reportService.getAllReports();
        model.addAttribute("reports", reports);
        model.addAttribute("pageTitle", "All Reports");
        return "reports";
    }

    @GetMapping("/view/{reportId}")
    public String viewReport(@PathVariable String reportId, Model model) {
        Report report = reportService.getReportById(reportId);

        if (report == null) {
            return "redirect:/reports/list";
        }

        model.addAttribute("report", report);
        model.addAttribute("summary", report.getSummary());
        model.addAttribute("pageTitle", report.getTitle());

        return "report-view";
    }

    @GetMapping("/generate")
    public String generateForm(Model model) {
        model.addAttribute("pageTitle", "Generate Report");
        return "report-form";
    }

    @PostMapping("/delete/{reportId}")
    public String deleteReport(@PathVariable String reportId) {
        reportService.deleteReport(reportId);
        return "redirect:/reports/list";
    }
}
