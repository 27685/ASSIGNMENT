package Q4;

import java.util.Date;

public class Invoice extends Inspection {
    private String invoiceNumber;
    private double invoiceAmount;

    public Invoice(int id, String orgName, String address, String email,
                   String departmentName, String departmentCode,
                   String supplierName, String tin, String contact,
                   String productName, double unitPrice, int quantity,
                   String poNumber, Date orderDate,
                   Date deliveryDate, String deliveredBy,
                   String inspectorName, String status, String remarks,
                   String invoiceNumber, double invoiceAmount) {
        super(id, orgName, address, email, departmentName, departmentCode,
                supplierName, tin, contact, productName, unitPrice, quantity,
                poNumber, orderDate, deliveryDate, deliveredBy,
                inspectorName, status, remarks);
        this.invoiceNumber = invoiceNumber;
        this.invoiceAmount = invoiceAmount;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public double getInvoiceAmount() {
        return invoiceAmount;
    }

    @Override
    public String toString() {
        return String.format("Invoice[No=%s, Amount=%.2f, PO=%s, Status=%s]",
                invoiceNumber, invoiceAmount, getPoNumber(), getStatus());
    }
}
