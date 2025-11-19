package Q4;

public class Supplier extends Department {
    private String supplierName;
    private String tin;
    private String contact;

    public Supplier(int id, String orgName, String address, String email,
                    String departmentName, String departmentCode,
                    String supplierName, String tin, String contact) {
        super(id, orgName, address, email, departmentName, departmentCode);
        this.supplierName = supplierName;
        this.tin = tin;
        this.contact = contact;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getTin() {
        return tin;
    }

    public String getContact() {
        return contact;
    }

    @Override
    public String toString() {
        return String.format("Supplier[ID=%d, Name=%s, TIN=%s, Contact=%s, Dept=%s, Org=%s]",
                id, supplierName, tin, contact, getDepartmentName(), name);
    }
}
