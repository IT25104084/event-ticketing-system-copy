package com.group121.ticketing_system.model;

public class BookingReport extends Report {
    private int totalBookings;
    private int confirmedBookings;
    private int cancelledBookings;
    private int pendingBookings;
    private String topEvent;

    public BookingReport() {
        super();
    }


    public BookingReport(String reportId, String title,
                         String generatedBy, String generatedAt,
                         String status, String periodFrom, String periodTo,
                         String notes, int totalBookings, int confirmedBookings,
                         int cancelledBookings, int pendingBookings,
                         String topEvent) {
        super(reportId, title, "BOOKING", generatedBy, generatedAt,
                status, periodFrom, periodTo, notes);
        this.totalBookings     = totalBookings;
        this.confirmedBookings = confirmedBookings;
        this.cancelledBookings = cancelledBookings;
        this.pendingBookings   = pendingBookings;
        this.topEvent          = topEvent;
    }

    @Override
    public String getSummary() {
        return "Booking Report | Total: " + totalBookings +
                " | Confirmed: " + confirmedBookings +
                " | Cancelled: " + cancelledBookings +
                " | Pending: "   + pendingBookings   +
                " | Top Event: " + topEvent;
    }

    @Override
    public String toFileLine() {
        return "BOOKING|" + toBaseLine() + "|" +
                totalBookings     + "|" +
                confirmedBookings + "|" +
                cancelledBookings + "|" +
                pendingBookings   + "|" +
                (topEvent == null ? "" : topEvent);
    }

    public static BookingReport fromFileLine(String[] p) {
        BookingReport r = new BookingReport();
        r.setReportId(p[1]);
        r.setTitle(p[2]);
        r.setReportType(p[3]);
        r.setGeneratedBy(p[4]);
        r.setGeneratedAt(p[5]);
        r.setStatus(p[6]);
        r.setPeriodFrom(p[7]);
        r.setPeriodTo(p[8]);
        r.setNotes(p[9]);
        r.totalBookings     = intOf(p[10]);
        r.confirmedBookings = intOf(p[11]);
        r.cancelledBookings = intOf(p[12]);
        r.pendingBookings   = intOf(p[13]);
        r.topEvent          = p.length > 14 ? p[14] : "";
        return r;
    }

    private static int intOf(String s) {
        try { return Integer.parseInt(s.trim()); }
        catch (Exception e) { return 0; }
    }

    public int    getTotalBookings()     { return totalBookings; }
    public int    getConfirmedBookings() { return confirmedBookings; }
    public int    getCancelledBookings() { return cancelledBookings; }
    public int    getPendingBookings()   { return pendingBookings; }
    public String getTopEvent()          { return topEvent; }

    public void setTotalBookings(int n)     { this.totalBookings = n; }
    public void setConfirmedBookings(int n) { this.confirmedBookings = n; }
    public void setCancelledBookings(int n) { this.cancelledBookings = n; }
    public void setPendingBookings(int n)   { this.pendingBookings = n; }
    public void setTopEvent(String e)       { this.topEvent = e; }
}
