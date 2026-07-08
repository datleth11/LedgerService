import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;

public class LedgerService {

    private final HashMap<String, AccountModel> accountStorage;
    private final ArrayList<TransactionRecord> transactionHistory;


    public LedgerService() {
        this.accountStorage = new HashMap<>();
        this.transactionHistory = new ArrayList<>();
    }

    public String createAccount(String ownerName, BigDecimal initialBalance) {
        AccountModel newAccount = new AccountModel(ownerName, initialBalance);
        String generatedID = newAccount.getAccountID();
        this.accountStorage.put(generatedID, newAccount);
        System.out.println("Account created for user " + ownerName + " with ID: " + generatedID);
        return generatedID;
    }

    public boolean transferFunds(String senderID, String receiverID, BigDecimal amount) {
        AccountModel sender = accountStorage.get(senderID);
        AccountModel receiver = accountStorage.get(receiverID);
        if (sender == null || receiver == null) {
            System.out.println("Cannot find account(s). Transfer cancelled.");
            return false;

        }
        if (senderID.equals(receiverID)) {
            System.out.println("Invalid Transfer. Please try again");
            return false;
        }
        if (sender.getBalance().compareTo(amount) < 0) {
            System.out.println("Insufficient Funds. Transfer cancelled.");
            return false;
        }

        sender.debit(amount);
        receiver.credit(amount);
        TransactionRecord receipt = new TransactionRecord(senderID, receiverID, amount);
        this.transactionHistory.add(receipt);
        return true;
    }

    public String IDLookUp(String ownerName) {
        for (AccountModel account : accountStorage.values()) {
            if (account.getOwnerName().equalsIgnoreCase(ownerName)) {
                return account.getAccountID();
            }
        }
        return null;
    }

    public BigDecimal getAccountBalance(String accountID) {
        AccountModel account = this.accountStorage.get(accountID);
        if (account != null) {
            return account.getBalance();
        }
        return BigDecimal.ZERO;
    }

    public void getTransactionHistory() {
        System.out.println("\n--- MASTER TRANSACTION LEDGER ---");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions recorded yet.");
            return;
        }

        for (TransactionRecord record : transactionHistory) {
            System.out.println("----------------------------------------");
            System.out.println("Timestamp:   " + record.getTimestamp());
            System.out.println("Receipt ID:  " + record.getTransactionID());
            System.out.println("Sender ID:   " + record.getSenderAccountID());
            System.out.println("Receiver ID: " + record.getReceiverAccountID());
            System.out.println("Amount:      $" + record.getAmount());
        }
        System.out.println("----------------------------------------\n");
    }

}
