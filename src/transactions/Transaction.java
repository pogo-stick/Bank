package transactions;

import java.time.LocalDateTime;
import java.util.UUID;

public class Transaction {
    public static final String logHeader = "TYPE\tAMOUNT\tDATE\tACCOUNT NUMBER\tSTATUS\tTRANSACTION ID";
    private final String id;
    private final TransactionType type;  //deposit or withdrawal
    private final int amount;
    private final LocalDateTime timestamp;
    private final String accountNumber;
    private final TransactionStatus status;

    private Transaction(TransactionType type, int amount, String accountNumber, TransactionStatus status) {
        this.status = status;
        this.id = UUID.randomUUID().toString().substring(0, 6);
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.accountNumber = accountNumber;
    }

    public static Transaction create(TransactionType type, int amount, String accountNumber, TransactionStatus status) {
        return new Transaction(type, amount, accountNumber, status);
    }

    public String logLine() {
        return String.format("%s\t%d$\t%s\t%s\t%s\t%s", type, amount, timestamp, accountNumber, status, id);
    }

    public void printTransactionDetails() {
        System.out.println("Type: " + type + ", Amount: " + amount + ", Status: " + status);
    }
}
