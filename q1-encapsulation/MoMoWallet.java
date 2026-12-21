  public class MoMoWallet {

    // 1. Private fields (Encapsulation)
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    // 2. Daily withdrawal limit
    public static final double DAILY_LIMIT = 5000.0;

    // 3. Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        // Validate phone number
        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException(
                "Phone number must be 10 digits starting with 0."
            );
        }

        // Validate PIN
        if (pin == null || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException(
                "PIN must contain exactly 4 digits."
            );
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    // 4. Deposit method
    public boolean deposit(double amount) {

        if (amount <= 0) {
            return false;
        }

        balance += amount;
        transactionCount++;

        return true;
    }

    // 5. Withdraw method
    public boolean withdraw(double amount, String pin) {

        // Check PIN
        if (!this.pin.equals(pin)) {
            return false;
        }

        // Check amount
        if (amount <= 0) {
            return false;
        }

        // Check available balance
        if (amount > balance) {
            return false;
        }

        // Check daily withdrawal limit
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }

    // 6. Transfer method
    public boolean transfer(MoMoWallet to, double amount, String pin) {

        // Reject null receiver
        if (to == null) {
            return false;
        }

        // Reject transfer to the same wallet
        if (to == this) {
            return false;
        }

        // Check amount
        if (amount <= 0) {
            return false;
        }

        // Withdraw from sender
        if (!withdraw(amount, pin)) {
            return false;
        }

        // Deposit into receiver's wallet
        if (!to.deposit(amount)) {
            // Refund sender if receiver deposit fails
            balance += amount;
            withdrawnToday -= amount;
            transactionCount--;
            return false;
        }

        return true;
    }

    // 7. Change PIN method
    public boolean changePin(String oldPin, String newPin) {

        // Check old PIN
        if (!this.pin.equals(oldPin)) {
            return false;
        }

        // Validate new PIN
        if (newPin == null || !newPin.matches("[0-9]{4}")) {
            return false;
        }

        pin = newPin;

        return true;
    }

    // 8. Getter methods only

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    // Return masked phone number
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3)
                + "****"
                + phoneNumber.substring(7);
    }

    // 9. Override toString()
    @Override
    public String toString() {

        return String.format(
            java.util.Locale.US,
            "%s (%s): GHS %.2f",
            ownerName,
            getMaskedPhone(),
            balance
        );
    }
}  

