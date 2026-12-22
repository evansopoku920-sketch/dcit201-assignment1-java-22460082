
public class NotificationTest {

    public static void main(String[] args) {

        // Create notification service
        NotificationService service = new NotificationService();

        // Valid SMS
        service.add(new SmsNotification(
                "0241234567",
                "Your registration was successful. Welcome to the faculty."
        ));

        // Valid Email
        service.add(new EmailNotification(
                "student@gmail.com",
                "Your examination timetable is now available."
        ));

        // Valid Push Notification
        service.add(new PushNotification(
                "tok_1234567890",
                "You have received a new announcement from your faculty."
        ));

        // Invalid SMS recipient
        service.add(new SmsNotification(
                "123456",
                "This message has an invalid phone number."
        ));

        // SMS longer than 160 characters
        String longMessage =
                "Dear student, this is an important announcement "
                + "from the faculty. Please ensure that you complete "
                + "your course registration before the deadline. "
                + "Failure to do so may affect your examination eligibility. "
                + "Thank you.";

        service.add(new SmsNotification(
                "0551234567",
                longMessage
        ));

        // Send all notifications
        double totalCost = service.sendAll();

        // Print total cost
        System.out.println("\n===== TOTAL NOTIFICATION COST =====");
        System.out.printf("Total Cost: GHS %.2f%n", totalCost);

        // Schedule notifications
        service.scheduleAll("2026-12-23 09:00 AM");
    }
}