import java.util.ArrayList;
import java.util.List;

public class BankAccount {

    private final String accountNumber;
    private int balance;
    private static final int creditLimit = 1000;
    private final List<Transaction> transactions;


    // constructors
    public BankAccount(String accountNumber, int balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public BankAccount() {
        this.accountNumber = "";
        this.balance = 0;
        this.transactions = new ArrayList<>();
    }

    public Transaction withdraw(int amount) {
        Transaction.TransactionType type = Transaction.TransactionType.WITHDRAWAL;
        TransactionStatus status = TransactionStatus.REJECTED;
        if (balance + creditLimit >= amount) {
            status = TransactionStatus.ACCEPTED;
            balance -= amount;
        }
        return processTransaction(type, amount, status);
    }

    public Transaction deposit(int amount) {
        Transaction.TransactionType type = Transaction.TransactionType.DEPOSIT;
        balance = balance + amount;
        return processTransaction(type, amount, TransactionStatus.ACCEPTED);
    }

    public void printTransactions() {
        for (Transaction transaction : transactions) {
            transaction.printDetails();
        }
    }

    private Transaction processTransaction(Transaction.TransactionType type, int amount, TransactionStatus status) {
        Transaction transaction = Transaction.create(type, amount, this.accountNumber, status);
        transactions.add(transaction);
        return transaction;
    }

    // setters and getters
    public void setBalance(int balance) {
        this.balance = balance;
    }

    public int getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }


}