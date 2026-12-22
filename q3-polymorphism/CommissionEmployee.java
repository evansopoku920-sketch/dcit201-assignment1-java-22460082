
public class CommissionEmployee extends Employee {

    // 1. Private fields
    private double salesTotal;
    private double commissionRate;

    // 2. Constructor
    public CommissionEmployee(String name, String staffId,
                              double baseSalary,
                              double salesTotal,
                              double commissionRate) {

        super(name, staffId, baseSalary);

        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    // 3. Calculate salary plus commission
    @Override
    public double calculatePay() {
        return super.calculatePay() + (salesTotal * commissionRate);
    }

    // 4. Return employee role
    @Override
    public String getRole() {
        return "Commission";
    }

    // 5. Getter for sales total
    public double getSalesTotal() {
        return salesTotal;
    }
}