
public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }

        int atPosition = getRecipient().indexOf('@');
        int dotPosition = getRecipient().indexOf('.', atPosition + 1);

        return atPosition > 0 && dotPosition > atPosition + 1
                && dotPosition < getRecipient().length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Cannot schedule Email: Invalid email address.";
        }

        return "Email to " + getRecipient()
                + " scheduled for " + dateTime;
    }
}