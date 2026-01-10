package accounts;

import transactions.Transaction;
import transactions.TransactionStatus;
import transactions.TransactionType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BankAccount {
    private static final int CREDIT_LIMIT = 1000;
    private final String owner;
    private final String accountNumber;
    private int currentBalance;
    private final List<Transaction> transactionHistory;

    private BankAccount(String owner) {
        this.owner = owner;
        this.accountNumber = UUID.randomUUID().toString().substring(0, 6);
        this.currentBalance = 0;
        this.transactionHistory = new ArrayList<>();
    }

    public static BankAccount create(String owner) {
        return new BankAccount(owner);
    }

    public Transaction makeTransaction(TransactionType type, int amount) {
        TransactionStatus status = switch (type) {
            case DEPOSIT -> deposit(amount);
            case WITHDRAWAL -> withdraw(amount);
            case UNDEFINED -> null;
        };
        Transaction transaction = Transaction.create(type, amount, accountNumber, status);
        transactionHistory.add(transaction);
        return transaction;
    }

    public void printTransactionHistory() {
        if (transactionHistory.isEmpty()) {
            System.out.printf("No transactions found for account %s.%n", accountNumber);
            return;
        }
        System.out.println(Transaction.logHeader);
        for (Transaction transaction : transactionHistory) {
            System.out.println(transaction.logLine());
        }
    }

    public void printAccountDetails() {
        System.out.printf("Account Owner: %s, Account Number: %s, Current Balance: %d$%n", owner, accountNumber, currentBalance);
    }

    private TransactionStatus deposit(int amount) {
        currentBalance += amount;
        return TransactionStatus.ACCEPTED;
    }

    private TransactionStatus withdraw(int amount) {
        if ((currentBalance - amount) >= CREDIT_LIMIT) {
            currentBalance -= amount;
            return TransactionStatus.ACCEPTED;
        }
        return TransactionStatus.REJECTED;
    }

    public String getOwner() {
        return owner;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public int getCurrentBalance() {
        return currentBalance;
    }
}