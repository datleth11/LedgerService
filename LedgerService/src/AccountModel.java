import java.math.BigDecimal;
import java.util.UUID;

class AccountModel {
    private String ownerName;
    private String accountID;
    private BigDecimal balance;

    public AccountModel(String ownerName, BigDecimal initialBalance) {
        this.accountID = UUID.randomUUID().toString();
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }

    //**Getters
    public String getOwnerName() {
        return ownerName;
    }

    public String getAccountID() {
        return accountID;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void credit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid Amount. Credit must be greater than 0.");
        }
        this.balance = this.balance.add(amount);
    }

    public void debit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid Amount. Debit must be greater than 0.");
        }
        if (amount.compareTo(balance) > 0) {
            throw new IllegalArgumentException("Insufficient Funds.");
        }
        this.balance = this.balance.subtract(amount);

    }
}
