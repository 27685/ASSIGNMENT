package Q4;

import java.util.Date;

public class Delivery extends PurchaseOrder {
    private Date deliveryDate;
    private String deliveredBy;

    public Delivery(int id, String orgName, String address, String email,
                    String departmentName, String departmentCode,
                    String supplierName, String tin, String contact,
                    String productName, double unitPrice, int quantity,
                    String poNumber, Date orderDate,
                    Date deliveryDate, String deliveredBy) {
        super(id, orgName, address, email, departmentName, departmentCode,
                supplierName, tin, contact, productName, unitPrice, quantity,
                poNumber, orderDate);
        this.deliveryDate = deliveryDate;
        this.deliveredBy = deliveredBy;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public String getDeliveredBy() {
        return deliveredBy;
    }

    @Override
    public String toString() {
        return String.format("Delivery[PO=%s, DeliveryDate=%s, DeliveredBy=%s, Product=%s]",
                getPoNumber(), deliveryDate, deliveredBy, getProductName());
    }
}
