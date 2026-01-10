import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transactions {
    public enum TransactionType {
        DEPOSIT, WITHDRAWAL
    }

    private final TransactionType type;
    private final int amount;
    public static String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    private final String accountNumber;

    public Transactions(TransactionType type, int amount, String timestamp, String accountNumber) {
        this.type = type;
        this.amount = amount;
        Transactions.timestamp = timestamp;
        this.accountNumber = accountNumber;
    }

    public String TransactionLog() {
        return type + ", " + amount + "$, " + timestamp + ", " + accountNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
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

