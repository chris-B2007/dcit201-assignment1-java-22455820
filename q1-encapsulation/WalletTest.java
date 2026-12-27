//Name: Bondam Christopher Kweku | ID: 22455820 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        try {
            System.out.println("===== TESTING MoMoWallet =====\n");

            // Create two wallets
            MoMoWallet w1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
            MoMoWallet w2 = new MoMoWallet("Kofi Asante", "0244556789", "5678");

            System.out.println("Test 1: Valid deposit");
            System.out.println("Deposit 1000 to w1: " + w1.deposit(1000));

            System.out.println("\nTest 2: Invalid deposit (negative)");
            System.out.println("Deposit -500 to w1: " + w1.deposit(-500));

            System.out.println("\nTest 3: Withdrawal with wrong PIN");
            System.out.println("Withdraw 100 with wrong PIN: " + w1.withdraw(100, "9999"));

            System.out.println("\nTest 4: Successful withdrawal");
            System.out.println("Withdraw 100 with correct PIN: " + w1.withdraw(100, "1234"));
            System.out.println("Balance after: " + w1.getBalance());

            System.out.println("\nTest 5: Transfer between wallets");
            w1.deposit(500);
            System.out.println("Transfer 200 from w1 to w2: " + w1.transfer(w2, 200, "1234"));
            System.out.println("w1 balance: " + w1.getBalance());
            System.out.println("w2 balance: " + w2.getBalance());

            System.out.println("\nTest 6: Withdrawal larger than balance");
            System.out.println("Withdraw 5000 (balance is " + w1.getBalance() + "): " + w1.withdraw(5000, "1234"));

            System.out.println("\nTest 7: Withdrawal breaking daily limit");
            System.out.println("Withdraw 4500: " + w1.withdraw(4500, "1234"));
            System.out.println("Withdraw 2000 (over limit): " + w1.withdraw(2000, "1234"));

            System.out.println("\nTest 8: PIN change");
            System.out.println("Change PIN from 1234 to 5555: " + w1.changePin("1234", "5555"));
            System.out.println("Try old PIN: " + w1.withdraw(100, "1234"));
            System.out.println("Try new PIN: " + w1.withdraw(100, "5555"));

            System.out.println("\nTest 9: Transaction count");
            System.out.println("w1 transactions: " + w1.getTransactionCount());

            System.out.println("\n===== FINAL WALLETS =====");
            System.out.println("w1: " + w1);
            System.out.println("w2: " + w2);

        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("\n===== INVALID PHONE TEST =====");
        try {
            MoMoWallet bad = new MoMoWallet("Test", "123", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
