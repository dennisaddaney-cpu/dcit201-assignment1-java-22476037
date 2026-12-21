import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    public NotificationService() {
        notifications = new ArrayList<>();
    }

    // Add notification
    public void add(Notification notification) {

        if (notification != null) {
            notifications.add(notification);
        }
    }

    // Send all notifications
    public double sendAll() {

        double totalCost = 0;

        for (Notification notification : notifications) {

            System.out.println(notification.send());
            System.out.println("--------------------------------");

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    // Schedule valid notifications
    public void scheduleAll(String dateTime) {

        for (Notification notification : notifications) {

            if (notification.isValidRecipient()
                    && notification instanceof Schedulable schedulable) {

                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}