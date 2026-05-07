package com.group121.ticketing_system.model;

public class EventReport  extends Report {

    private int    totalEvents;
    private int    activeEvents;
    private int    cancelledEvents;
    private int    totalTicketsSold;
    private String mostPopularEvent;


    public EventReport() { super(); }

    public EventReport(String reportId, String title,
                       String generatedBy, String generatedAt,
                       String status, String periodFrom, String periodTo,
                       String notes, int totalEvents, int activeEvents,
                       int cancelledEvents, int totalTicketsSold,
                       String mostPopularEvent) {
        super(reportId, title, "EVENT", generatedBy, generatedAt,
                status, periodFrom, periodTo, notes);
        this.totalEvents      = totalEvents;
        this.activeEvents     = activeEvents;
        this.cancelledEvents  = cancelledEvents;
        this.totalTicketsSold = totalTicketsSold;
        this.mostPopularEvent = mostPopularEvent;
    }

    @Override
    public String getSummary() {
        return "Event Report | Total: " + totalEvents +
                " | Active: "       + activeEvents +
                " | Cancelled: "    + cancelledEvents +
                " | Tickets Sold: " + totalTicketsSold +
                " | Most Popular: " + mostPopularEvent;
    }

    @Override
    public String toFileLine() {
        return "EVENT|" + toBaseLine() + "|" +
                totalEvents + "|" + activeEvents + "|" +
                cancelledEvents + "|" + totalTicketsSold + "|" +
                (mostPopularEvent == null ? "" : mostPopularEvent);
    }

    public static EventReport fromParts(String[] p) {
        EventReport r = new EventReport();
        r.setReportId(p[1]);    r.setTitle(p[2]);
        r.setReportType(p[3]);  r.setGeneratedBy(p[4]);
        r.setGeneratedAt(p[5]); r.setStatus(p[6]);
        r.setPeriodFrom(p[7]);  r.setPeriodTo(p[8]);
        r.setNotes(p[9]);
        r.totalEvents      = toInt(p[10]);
        r.activeEvents     = toInt(p[11]);
        r.cancelledEvents  = toInt(p[12]);
        r.totalTicketsSold = toInt(p[13]);
        r.mostPopularEvent = p.length > 14 ? p[14] : "";
        return r;
    }

    private static int toInt(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; }
    }

    public int    getTotalEvents()      { return totalEvents; }
    public int    getActiveEvents()     { return activeEvents; }
    public int    getCancelledEvents()  { return cancelledEvents; }
    public int    getTotalTicketsSold() { return totalTicketsSold; }
    public String getMostPopularEvent() { return mostPopularEvent; }

    public void setTotalEvents(int v)         { this.totalEvents = v; }
    public void setActiveEvents(int v)        { this.activeEvents = v; }
    public void setCancelledEvents(int v)     { this.cancelledEvents = v; }
    public void setTotalTicketsSold(int v)    { this.totalTicketsSold = v; }
    public void setMostPopularEvent(String v) { this.mostPopularEvent = v; }
}
