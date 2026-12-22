
public class PayrollTest {

    public static void main(String[] args) {

        // 1. Create one of each employee type
        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 5000.00),

            new HourlyEmployee("Kofi Asante", "ST002", 20.00, 170),

            new CommissionEmployee("Abena Owusu", "ST003",
                    2000.00, 10000.00, 0.05),

            new Intern("Yaw Boateng", "ST004")
        };

        // 2. Print details of all employees
        System.out.println("===== STAFF PAYROLL DETAILS =====");

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println("--------------------------------");
        }

        // 3. Print total payroll
        System.out.println("\n===== TOTAL PAYROLL =====");

        double total = Payroll.totalPayroll(staff);

        System.out.printf("Total Payroll: GHS %.2f%n", total);

        // 4. Test both bonus methods
        System.out.println("\n===== BONUS CALCULATIONS =====");

        Employee selectedEmployee = staff[0];

        System.out.printf("10%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(selectedEmployee));

        System.out.printf("15%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(selectedEmployee, 15));

        // 5. Describe every employee
        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}