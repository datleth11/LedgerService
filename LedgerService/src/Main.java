
import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        boolean running = true;
        LedgerService ledger = new LedgerService();
        Scanner scanner = new Scanner(System.in);

        while (running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Register New Account");
            System.out.println("2. Transfer Funds");
            System.out.println("3. View Master Transaction History");
            System.out.println("4. Exit");
            System.out.print("Select an option (1-4): ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("--- Register Account ---");
                    System.out.println("--- Enter the user's full name: ");
                    String username = scanner.nextLine();

                    System.out.println("Enter your initial Balance: ");
                    BigDecimal initial_balance = scanner.nextBigDecimal();
                    scanner.nextLine();

                    ledger.createAccount(username, initial_balance);
                    System.out.println("Register Complete!");

                    break;

                case 2:
                    System.out.println("--- Sending Money ---");
                    System.out.println("Enter Sender's full name: ");
                    String senderName = scanner.nextLine();

                    System.out.println("Enter Receiver's full name: ");
                    String receiverName = scanner.nextLine();

                    String sID = ledger.IDLookUp(senderName);
                    String rID = ledger.IDLookUp(receiverName);

                    if (sID == null || rID == null) {
                        System.out.println("Transaction Error. Unable to find Account(s).");
                        break;
                    }
                    System.out.println("Enter Transfer Amount: ");
                    BigDecimal amount = scanner.nextBigDecimal();
                    scanner.nextLine();

                    boolean success = ledger.transferFunds(sID, rID, amount);
                    if (success) {
                        System.out.println("Transfer Complete!");

                        BigDecimal remainingBalance = ledger.getAccountBalance(sID);
                        System.out.println("Remaining balance: $" + remainingBalance);
                    } else {
                        System.out.println("Transfer failed. Balances were not modified.");
                    }
                    break;
                case 3:
                    ledger.getTransactionHistory();
                    break;
                case 4:
                    System.out.println("Thank you for using Dat Le's Secure Ledger Engine.");
                    running = false;
                    break;
            }

        }

    }

}
