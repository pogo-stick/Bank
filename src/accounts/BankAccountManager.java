package accounts;

import java.util.ArrayList;
import java.util.List;

public class BankAccountManager {
    private final List<BankAccount> accounts;

    public BankAccountManager() {
        this.accounts = new ArrayList<>();
    }

    public List<BankAccount> getAllAccounts() {
        return accounts;
    }

    public void printAllAccountDetails() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }
        for (BankAccount account : accounts) {
            account.printAccountDetails();
        }
    }

    public BankAccount searchByAccountNumber(String accountNumber) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        printAccountNotFound();
        return null;
    }

    public BankAccount searchByAccountOwner(String owner) {
        for (BankAccount account : accounts) {
            if (account.getOwner().equals(owner)) {
                return account;
            }
        }
        printAccountNotFound();
        return null;
    }

    public BankAccount createAccount(String owner) {
        BankAccount account = BankAccount.create(owner);
        accounts.add(account);
        return account;
    }

    public void deleteAccount(BankAccount account) {
        accounts.remove(account);
    }

    private static void printAccountNotFound() {
        System.out.println("Account not found.");
    }

}
