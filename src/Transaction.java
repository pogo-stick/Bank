import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    public enum TransactionType {
        DEPOSIT, WITHDRAWAL
    }

    private final TransactionType type;
    private final TransactionStatus status;
    private final int amount;
    private final String timestamp;
    private final String accountNumber;

    private Transaction(TransactionType type, int amount, String accountNumber, TransactionStatus status) {
        this.type = type;
        this.status = status;
        this.amount = amount;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.accountNumber = accountNumber;
    }

    public static Transaction create(TransactionType type, int amount, String accountNumber, TransactionStatus status) {
        return new Transaction(type, amount, accountNumber, status);
    }

    public void printDetails() {
        System.out.println(type + ", " + amount + "$, " + timestamp + ", " + accountNumber);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public int getAmount() {
        return amount;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public TransactionType getType() {
        return type;
    }

}

