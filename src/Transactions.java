public class Transactions {
    private final boolean type;  //deposit or withdrawal
    private int amount;
    private String timestamp;
    private final String accountNumber;

    public Transactions(boolean type, int amount, String timestamp, String accountNumber) {
        this.type = type;
        this.amount = amount;
        this.timestamp = timestamp;
        this.accountNumber = accountNumber;
    }
    public String TransactionLog() {
        return type + ", " + amount + "$, " + timestamp + ", " + accountNumber;
    }

}
