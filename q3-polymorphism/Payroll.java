
public class Payroll {

    // 1. Calculate total payroll
    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // 2. Calculate default bonus of 10%
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // 3. Calculate bonus using a given percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    // 4. Describe each employee using pattern matching
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return e.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";

        } else if (e instanceof CommissionEmployee commission) {
            return e.getName() + " made sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal()) + ".";

        } else if (e instanceof Intern) {
            return e.getName() + " is on a fixed stipend of GHS "
                    + String.format("%.2f", e.calculatePay()) + ".";

        } else {
            return e.getName() + " is a salaried employee on a fixed monthly salary.";
        }
    }
}