package Q4;

import java.util.Date;

public class Inspection extends Delivery {
    private String inspectorName;
    private String status;
    private String remarks;

    public Inspection(int id, String orgName, String address, String email,
                      String departmentName, String departmentCode,
                      String supplierName, String tin, String contact,
                      String productName, double unitPrice, int quantity,
                      String poNumber, Date orderDate,
                      Date deliveryDate, String deliveredBy,
                      String inspectorName, String status, String remarks) {
        super(id, orgName, address, email, departmentName, departmentCode,
                supplierName, tin, contact, productName, unitPrice, quantity,
                poNumber, orderDate, deliveryDate, deliveredBy);
        this.inspectorName = inspectorName;
        this.status = status;
        this.remarks = remarks;
    }

    public String getInspectorName() {
        return inspectorName;
    }

    public String getStatus() {
        return status;
    }

    public String getRemarks() {
        return remarks;
    }

    @Override
    public String toString() {
        return String.format("Inspection[PO=%s, Inspector=%s, Status=%s, Remarks=%s]",
                getPoNumber(), inspectorName, status, remarks);
    }
}
