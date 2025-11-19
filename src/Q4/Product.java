package Q4;

public class Product extends Supplier {
    private String productName;
    private double unitPrice;
    private int quantity;

    public Product(int id, String orgName, String address, String email,
                   String departmentName, String departmentCode,
                   String supplierName, String tin, String contact,
                   String productName, double unitPrice, int quantity) {
        super(id, orgName, address, email, departmentName, departmentCode,
                supplierName, tin, contact);
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getProductName() {
        return productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return unitPrice * quantity;
    }

    @Override
    public String toString() {
        return String.format("Product[ID=%d, Name=%s, Price=%.2f, Qty=%d, Total=%.2f, Supplier=%s]",
                id, productName, unitPrice, quantity, getTotalPrice(), getSupplierName());
    }
}
