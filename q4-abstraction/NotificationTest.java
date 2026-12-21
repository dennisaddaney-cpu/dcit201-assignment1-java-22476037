public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS
        Notification sms = new SmsNotification(
                "0241234567",
                "Your examination timetable has been released. Please check the student portal for more information."
        );

        // Valid Email
        Notification email = new EmailNotification(
                "student@gmail.com",
                "Dear student, your registration has been confirmed."
        );

        // Valid Push Notification
        Notification push = new PushNotification(
                "tok_123456789",
                "You have received a new notification from the faculty."
        );

        // Invalid SMS recipient
        Notification invalidSms = new SmsNotification(
                "123456789",
                "This notification has an invalid phone number."
        );

        // SMS longer than 160 characters
        Notification longSms = new SmsNotification(
                "0551234567",
                "The faculty wishes to inform all students that the semester examination timetable has been published. Kindly visit the student portal to check your examination dates, times and venues. Please prepare accordingly."
        );

        // Add notifications
        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        // Send all notifications
        System.out.println("========== SENDING NOTIFICATIONS ==========");

        double totalCost = service.sendAll();

        // Print total cost
        System.out.println("\nTOTAL NOTIFICATION COST: GHS "
                + String.format("%.2f", totalCost));

        // Schedule notifications
        System.out.println("\n========== SCHEDULING NOTIFICATIONS ==========");

        service.scheduleAll("2026-12-25 08:00");
    }
}