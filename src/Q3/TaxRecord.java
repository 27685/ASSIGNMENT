package Q3;

public class TaxRecord {
    int id;
    private String name;
    private String nid;
    private int age;
    private String company;
    private double monthlySalary;
    private double declaredIncome;
    private double assessedTax;
    private double paidAmount;

    public TaxRecord(String name, String nid, int age, String company, double monthlySalary, double declaredIncome) throws TaxDataException {
        if (name == null || name.trim().isEmpty()) {
            throw new TaxDataException("Name cannot be empty");
        }
        if (nid == null || nid.trim().isEmpty()) {
            throw new TaxDataException("NID cannot be empty");
        }
        if (age < 0) {
            throw new TaxDataException("Age cannot be negative");
        }
        if (monthlySalary < 0) {
            throw new TaxDataException("Monthly salary cannot be negative");
        }
        if (declaredIncome < 0) {
            throw new TaxDataException("Declared income cannot be negative");
        }

        this.name = name;
        this.nid = nid;
        this.age = age;
        this.company = company;
        this.monthlySalary = monthlySalary;
        this.declaredIncome = declaredIncome;
        this.assessedTax = 0.0;
        this.paidAmount = 0.0;
    }

    public String getNid() {
        return nid;
    }

    public void setDeclaredIncome(double declaredIncome) throws TaxDataException {
        if (declaredIncome < 0) {
            throw new TaxDataException("Declared income cannot be negative");
        }
        this.declaredIncome = declaredIncome;
    }

    public void assessTax() {
        // Simple progressive tax calculation
        // Example: 0% for first 100,000, 10% for next 100,000, 20% for next 100,000, 30% above
        double taxable = declaredIncome;
        double tax = 0.0;

        if (taxable <= 100000) {
            tax = 0.0;
        } else if (taxable <= 200000) {
            tax = (taxable - 100000) * 0.10;
        } else if (taxable <= 300000) {
            tax = 100000 * 0.10 + (taxable - 200000) * 0.20;
        } else {
            tax = 100000 * 0.10 + 100000 * 0.20 + (taxable - 300000) * 0.30;
        }

        this.assessedTax = tax;
    }

    public double getAssessedTax() {
        return assessedTax;
    }

    public double computePayableTax() {
        return assessedTax - paidAmount;
    }

    public void makePayment(double amount) throws TaxDataException {
        if (amount < 0) {
            throw new TaxDataException("Payment amount cannot be negative");
        }
        if (amount > computePayableTax()) {
            throw new TaxDataException("Payment amount exceeds payable tax");
        }
        this.paidAmount += amount;
    }

    @Override
    public String toString() {
        return String.format("ID=%d, Name=%s, NID=%s, Age=%d, Company=%s, Salary=%.2f, Declared=%.2f, Assessed=%.2f, Paid=%.2f, Payable=%.2f",
                id, name, nid, age, company, monthlySalary, declaredIncome, assessedTax, paidAmount, computePayableTax());
    }
}
