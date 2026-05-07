package com.group121.ticketing_system.model;

public class RevenueReport extends Report {

    private double totalRevenue;
    private double totalRefunds;
    private double netRevenue;
    private int    totalTransactions;
    private int    paidTransactions;

    public RevenueReport() { super(); }

    public RevenueReport(String reportId, String title,
                         String generatedBy, String generatedAt,
                         String status, String periodFrom, String periodTo,
                         String notes, double totalRevenue, double totalRefunds,
                         int totalTransactions, int paidTransactions) {
        super(reportId, title, "REVENUE", generatedBy, generatedAt,
                status, periodFrom, periodTo, notes);
        this.totalRevenue      = totalRevenue;
        this.totalRefunds      = totalRefunds;
        this.netRevenue        = totalRevenue - totalRefunds;
        this.totalTransactions = totalTransactions;
        this.paidTransactions  = paidTransactions;
    }

    @Override
    public String getSummary() {
        return "Revenue Report | Total: Rs." + totalRevenue +
                " | Refunds: Rs." + totalRefunds +
                " | Net: Rs."     + netRevenue +
                " | Transactions: " + totalTransactions +
                " | Paid: "         + paidTransactions;
    }

    @Override
    public String toFileLine() {
        return "REVENUE|" + toBaseLine() + "|" +
                totalRevenue + "|" + totalRefunds + "|" +
                netRevenue   + "|" + totalTransactions + "|" +
                paidTransactions;
    }

    public static RevenueReport fromParts(String[] p) {
        RevenueReport r = new RevenueReport();
        r.setReportId(p[1]);    r.setTitle(p[2]);
        r.setReportType(p[3]);  r.setGeneratedBy(p[4]);
        r.setGeneratedAt(p[5]); r.setStatus(p[6]);
        r.setPeriodFrom(p[7]);  r.setPeriodTo(p[8]);
        r.setNotes(p[9]);
        r.totalRevenue      = toDbl(p[10]);
        r.totalRefunds      = toDbl(p[11]);
        r.netRevenue        = toDbl(p[12]);
        r.totalTransactions = toInt(p[13]);
        r.paidTransactions  = toInt(p[14]);
        return r;
    }

    private static double toDbl(String s) {
        try { return Double.parseDouble(s.trim()); } catch (Exception e) { return 0; }
    }
    private static int toInt(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; }
    }

    public void recalcNet() { this.netRevenue = this.totalRevenue - this.totalRefunds; }

    public double getTotalRevenue()      { return totalRevenue; }
    public double getTotalRefunds()      { return totalRefunds; }
    public double getNetRevenue()        { return netRevenue; }
    public int    getTotalTransactions() { return totalTransactions; }
    public int    getPaidTransactions()  { return paidTransactions; }


    public void setTotalRevenue(double v)   { this.totalRevenue = v; recalcNet(); }
    public void setTotalRefunds(double v)   { this.totalRefunds = v; recalcNet(); }
    public void setNetRevenue(double v)     { this.netRevenue = v; }
    public void setTotalTransactions(int v) { this.totalTransactions = v; }
    public void setPaidTransactions(int v)  { this.paidTransactions = v; }
}

