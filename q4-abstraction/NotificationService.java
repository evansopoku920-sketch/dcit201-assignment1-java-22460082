
import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    // Constructor
    public NotificationService() {
        notifications = new ArrayList<>();
    }

    // Add notification
    public void add(Notification notification) {
        notifications.add(notification);
    }

    // Send all notifications
    public double sendAll() {

        double totalCost = 0.0;

        System.out.println("===== SENDING NOTIFICATIONS =====");

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }

            System.out.println("--------------------------------");
        }

        return totalCost;
    }

    // Schedule only valid schedulable notifications
    public void scheduleAll(String dateTime) {

        System.out.println("\n===== SCHEDULED NOTIFICATIONS =====");

        for (Notification notification : notifications) {

            if (notification instanceof Schedulable schedulable) {

                if (notification.isValidRecipient()) {
                    System.out.println(
                            schedulable.schedule(dateTime)
                    );
                }
            }
        }
    }
}