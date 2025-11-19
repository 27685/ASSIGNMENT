package Q4;

public class Department extends Organization {
    private String departmentName;
    private String departmentCode;

    public Department(int id, String orgName, String address, String email,
                      String departmentName, String departmentCode) {
        super(id, orgName, address, email);
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    @Override
    public String toString() {
        return String.format("Department[ID=%d, Org=%s, DeptName=%s, DeptCode=%s, Address=%s, Email=%s]",
                id, name, departmentName, departmentCode, address, email);
    }
}
