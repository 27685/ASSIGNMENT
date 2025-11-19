package Q4;

import java.util.List;

public class ProcurementReport {
    private String reportDate;
    private String summary;

    public ProcurementReport(String reportDate, String summary) {
        this.reportDate = reportDate;
        this.summary = summary;
    }

    public String getReportDate() {
        return reportDate;
    }

    public String getSummary() {
        return summary;
    }

    public static double calculateTotal(List<Invoice> invoices) {
        double total = 0.0;
        for (Invoice invoice : invoices) {
            total += invoice.getInvoiceAmount();
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("ProcurementReport[Date=%s, Summary=%s]",
                reportDate, summary);
    }
}
