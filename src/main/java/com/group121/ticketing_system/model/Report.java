package com.group121.ticketing_system.model;

public abstract class Report  {

    private String reportId;
    private String title;
    private String reportType;
    private String generatedBy;
    private String generatedAt;
    private String status;
    private String periodFrom;
    private String periodTo;
    private String notes;


    public Report() {}

    public Report(String reportId, String title, String reportType,
                  String generatedBy, String generatedAt, String status,
                  String periodFrom, String periodTo, String notes) {
        this.reportId    = reportId;
        this.title       = title;
        this.reportType  = reportType;
        this.generatedBy = generatedBy;
        this.generatedAt = generatedAt;
        this.status      = status;
        this.periodFrom  = periodFrom;
        this.periodTo    = periodTo;
        this.notes       = notes;
    }

    public abstract String getSummary();
    protected String toBaseLine() {
        return reportId    + "|" +
                title       + "|" +
                reportType  + "|" +
                generatedBy + "|" +
                generatedAt + "|" +
                status      + "|" +
                periodFrom  + "|" +
                periodTo    + "|" +
                (notes == null ? "" : notes);
    }

    public abstract String toFileLine();

    public String getReportId()    { return reportId; }
    public String getTitle()       { return title; }
    public String getReportType()  { return reportType; }
    public String getGeneratedBy() { return generatedBy; }
    public String getGeneratedAt() { return generatedAt; }
    public String getStatus()      { return status; }
    public String getPeriodFrom()  { return periodFrom; }
    public String getPeriodTo()    { return periodTo; }
    public String getNotes()       { return notes; }

    public void setReportId(String reportId)       { this.reportId = reportId; }
    public void setTitle(String title)             { this.title = title; }
    public void setReportType(String reportType)   { this.reportType = reportType; }
    public void setGeneratedBy(String generatedBy) { this.generatedBy = generatedBy; }
    public void setGeneratedAt(String generatedAt) { this.generatedAt = generatedAt; }
    public void setStatus(String status)           { this.status = status; }
    public void setPeriodFrom(String periodFrom)   { this.periodFrom = periodFrom; }
    public void setPeriodTo(String periodTo)       { this.periodTo = periodTo; }
    public void setNotes(String notes)             { this.notes = notes; }
}
