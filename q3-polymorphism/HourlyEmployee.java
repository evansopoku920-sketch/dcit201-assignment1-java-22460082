
public class HourlyEmployee extends Employee {

    // 1. Private fields
    private double hourlyRate;
    private double hoursWorked;

    // 2. Constructor
    public HourlyEmployee(String name, String staffId,
                          double hourlyRate, double hoursWorked) {

        super(name, staffId, 0);

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    // 3. Calculate hourly pay including overtime
    @Override
    public double calculatePay() {

        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        } else {
            double normalPay = 160 * hourlyRate;
            double overtimeHours = hoursWorked - 160;
            double overtimePay = overtimeHours * hourlyRate * 1.5;

            return normalPay + overtimePay;
        }
    }

    // 4. Return employee role
    @Override
    public String getRole() {
        return "Hourly";
    }

    // 5. Getter for hours worked
    public double getHoursWorked() {
        return hoursWorked;
    }
}
