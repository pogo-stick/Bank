import java.time.LocalDateTime;

public class BankAccount {

    public final String accountNumber;
    public final int initialBalance;
    public int currentBalance;
    public String transactionLog;
    public final int creditLimit = 1000;


    // constructors
    public BankAccount(String accountNumber, int initialBalance, int currentBalance, String transactionLog) {
        this.accountNumber = accountNumber;
        this.initialBalance = initialBalance;
        this.currentBalance = currentBalance;
        this.transactionLog = transactionLog;
    }

    public void withdraw(int amount) {
        if (amount > 0 && currentBalance - amount >= -creditLimit) {
            currentBalance -= amount;
            transactionLog += "Withdrawal, " + amount + "$, " + Transactions.timestamp;
        }
    }

    public void deposit(int amount) {
        if (amount > 0) {
            currentBalance += amount;
        }
    }

    public void processTransaction(Transactions transaction) {
        int amount = transaction.getAmount();
        transaction.getTimestamp();

        switch (transaction.getType()) {
            case DEPOSIT:
                deposit(amount);
                break;
            case WITHDRAWAL:
                withdraw(amount);
                break;
        }
    }

    // setters and getters
    public void setCurrentBalance(int currentBalance) {
        this.currentBalance = currentBalance;
    }

    public int getCurrentBalance() {
        return currentBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public int getInitialBalance() {
        return initialBalance;
    }


}