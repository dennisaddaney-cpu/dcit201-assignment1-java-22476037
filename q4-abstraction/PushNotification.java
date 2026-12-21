public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push Notification";
    }

    @Override
    public boolean isValidRecipient() {

        String token = getRecipient();

        return token != null
                && token.startsWith("tok_")
                && token.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}