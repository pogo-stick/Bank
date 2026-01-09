public class BankAccount {
    public final String accountNumber;
    public final int initialBalance;
    public int currentBalance;
    public final int creditLimit = 1000;

// constructors
    public BankAccount(String accountNumber, int initialBalance, int currentBalance) {
        this.accountNumber = accountNumber;
        this.initialBalance = initialBalance;
        this.currentBalance = currentBalance;
    }

    public void AccountCreator() {

    }

    public void withdraw(int amount) {
        if (amount > 0 && currentBalance - amount >= -creditLimit) {
            currentBalance -= amount;
        }
    }

    public void deposit(int amount) {
        if (amount > 0) {
            currentBalance += amount;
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