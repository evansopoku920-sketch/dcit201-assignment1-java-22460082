
public class Intern extends Employee {

    // Constructor
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.00);
    }

    // Override employee role
    @Override
    public String getRole() {
        return "Intern";
    }
}