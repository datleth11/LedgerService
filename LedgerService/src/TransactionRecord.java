import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

class TransactionRecord {
    private final String transactionID;
    private final String receiverAccountID;
    private final String senderAccountID;
    private final BigDecimal amount;
    private final LocalDateTime timestamp;

    public TransactionRecord( String senderAccountID, String receiverAccountID, BigDecimal amount) {

        this.transactionID = UUID.randomUUID().toString();
        this.receiverAccountID = receiverAccountID;
        this.amount = amount;
        this.timestamp = java.time.LocalDateTime.now();
        this.senderAccountID = senderAccountID;
    }


    public String getTransactionID() {
        return transactionID;
    }

    public String getReceiverAccountID() {
        return receiverAccountID;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getSenderAccountID() {
        return senderAccountID;
    }

}
