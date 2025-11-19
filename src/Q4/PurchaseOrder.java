package Q4;

import java.util.Date;

public class PurchaseOrder extends Product {
    private String poNumber;
    private Date orderDate;

    public PurchaseOrder(int id, String orgName, String address, String email,
                         String departmentName, String departmentCode,
                         String supplierName, String tin, String contact,
                         String productName, double unitPrice, int quantity,
                         String poNumber, Date orderDate) {
        super(id, orgName, address, email, departmentName, departmentCode,
                supplierName, tin, contact, productName, unitPrice, quantity);
        this.poNumber = poNumber;
        this.orderDate = orderDate;
    }

    public String getPoNumber() {
        return poNumber;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    @Override
    public String toString() {
        return String.format("PurchaseOrder[PO=%s, Date=%s, Product=%s, Qty=%d, Total=%.2f]",
                poNumber, orderDate, getProductName(), getQuantity(), getTotalPrice());
    }
}
