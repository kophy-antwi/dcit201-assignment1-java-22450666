// Name: Antwi Silas
// Student ID: 22450666
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        // Create two wallets
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");

        // Valid and invalid deposit
        System.out.println("Deposit 10000 (expect true): " + ama.deposit(10000));
        System.out.println("Deposit -50 (expect false): " + ama.deposit(-50));

        // Withdrawal with wrong PIN, then a successful one
        System.out.println("Withdraw with wrong PIN (expect false): " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 200 (expect true): " + ama.withdraw(200, "1234"));

        // Transfer between wallets
        System.out.println("Transfer 500 to Kofi (expect true): " + ama.transfer(kofi, 500, "1234"));

        // Transfer to null and to the same wallet
        System.out.println("Transfer to null (expect false): " + ama.transfer(null, 100, "1234"));
        System.out.println("Transfer to same wallet (expect false): " + ama.transfer(ama, 100, "1234"));

        // More than the balance (Kofi has 500)
        System.out.println("Withdraw 1000 from 500 (expect false): " + kofi.withdraw(1000, "4321"));

        // Breaks the daily limit (Ama has used 700, and 700 + 4500 > 5000)
        System.out.println("Withdraw 4500 over daily limit (expect false): " + ama.withdraw(4500, "1234"));

        // PIN change
        System.out.println("Change PIN (expect true): " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw with old PIN (expect false): " + ama.withdraw(50, "1234"));

        // Invalid new PIN (the current PIN is correct)
        System.out.println("Change PIN to 12ab (expect false): " + ama.changePin("5678", "12ab"));

        // Invalid phone number
        try {
            new MoMoWallet("Yaw Owusu", "12345", "1111");
            System.out.println("Invalid phone was accepted (this is wrong)");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        // Invalid PIN in the constructor
        try {
            new MoMoWallet("Yaw Owusu", "0201234567", "12");
            System.out.println("Invalid PIN was accepted (this is wrong)");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught: " + e.getMessage());
        }

        // Both transaction counts
        System.out.println("Ama's transactions (expect 3): " + ama.getTransactionCount());
        System.out.println("Kofi's transactions (expect 1): " + kofi.getTransactionCount());

        // Getters
        System.out.println("Owner name: " + ama.getOwnerName());
        System.out.println("Phone number: " + ama.getPhoneNumber());
        System.out.println("Balance: " + ama.getBalance());
        System.out.println("Masked phone: " + ama.getMaskedPhone());

        // Print both wallets
        System.out.println(ama);
        System.out.println(kofi);
    }
}