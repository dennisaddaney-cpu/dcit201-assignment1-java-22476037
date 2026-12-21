 public class WalletTest {

    public static void main(String[] args) {

        // 1. Create two wallets
        MoMoWallet wallet1 = new MoMoWallet(
            "Ama Mensah", "0241234567", "1234"
        );

        MoMoWallet wallet2 = new MoMoWallet(
            "John Mensah", "0559876543", "5678"
        );

        System.out.println("===== MOBILE MONEY WALLET TEST =====");

        // 2. Valid deposit
        System.out.println("\n1. Valid Deposit:");

        System.out.println(
            "Deposit GHS 6000: " + wallet1.deposit(6000)
        );

        // 3. Invalid deposit
        System.out.println("\n2. Invalid Deposit:");

        System.out.println(
            "Deposit GHS -100: " + wallet1.deposit(-100)
        );

        // 4. Withdrawal with wrong PIN
        System.out.println("\n3. Withdrawal with Wrong PIN:");

        System.out.println(
            "Withdraw GHS 500: " + wallet1.withdraw(500, "9999")
        );

        // 5. Successful withdrawal
        System.out.println("\n4. Successful Withdrawal:");

        System.out.println(
            "Withdraw GHS 1000: " + wallet1.withdraw(1000, "1234")
        );

        // 6. Transfer between wallets
        System.out.println("\n5. Transfer Between Wallets:");

        System.out.println(
            "Transfer GHS 500: " +
            wallet1.transfer(wallet2, 500, "1234")
        );

        // 7. Withdrawal larger than balance
        System.out.println("\n6. Withdrawal Larger Than Balance:");

        System.out.println(
            "Withdraw GHS 7000: " + wallet1.withdraw(7000, "1234")
        );

        // 8. Withdrawal that breaks daily limit
        System.out.println("\n7. Withdrawal Above Daily Limit:");

        System.out.println(
            "Withdraw GHS 4000: " + wallet1.withdraw(4000, "1234")
        );

        // 9. Change PIN
        System.out.println("\n8. Change PIN:");

        System.out.println(
            "Change PIN from 1234 to 4321: " +
            wallet1.changePin("1234", "4321")
        );

        // Test the new PIN
        System.out.println(
            "Withdraw using new PIN: " +
            wallet1.withdraw(100, "4321")
        );

        // 10. Invalid phone number
        System.out.println("\n9. Invalid Phone Number:");

        try {

            MoMoWallet wallet3 = new MoMoWallet(
                "Peter Emell", "123456", "1111"
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                "Error caught: " + e.getMessage()
            );
        }

        // 11. Display final wallet information
        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\nTransaction Count:");

        System.out.println(
            wallet1.getOwnerName() + ": " +
            wallet1.getTransactionCount()
        );

        System.out.println(
            wallet2.getOwnerName() + ": " +
            wallet2.getTransactionCount()
        );
    }
}  
