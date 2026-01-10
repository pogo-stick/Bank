package atm;

import accounts.BankAccount;
import accounts.BankAccountManager;
import transactions.Transaction;
import transactions.TransactionType;

import java.util.List;
import java.util.Scanner;

import static atm.AtmMenu.ACCOUNT;
import static atm.AtmMenu.TRANSACTION;
import static transactions.TransactionType.DEPOSIT;
import static transactions.TransactionType.WITHDRAWAL;
import static transactions.TransactionType.UNDEFINED;

public class ATM {
    private static final BankAccountManager manager = new BankAccountManager();
    private static AtmMenu currentAtmMenu = ACCOUNT;
    private static BankAccount currentAccount = null;

    static void main() {

        printWelcome();
        while (true) {
            switch (currentAtmMenu) {
                case ACCOUNT -> {
                    printAccountMenu();
                    int userInput = new Scanner(System.in).nextInt();
                    doAccountOperation(userInput);
                }
                case TRANSACTION -> {
                    printTransactionMenu();
                    int userInput = new Scanner(System.in).nextInt();
                    doTransactionOperation(userInput);
                }
            }
        }
    }

    private static void doTransactionOperation(int userInput) {
        if (userInput < 1 || userInput > 3) {
            printInvalidInput();
        }
        switch (userInput) {
            case 1 -> makeTransaction();
            case 2 -> viewTransactionHistory();
            case 3 -> backToAccountMenu();
        }
    }

    private static void backToAccountMenu() {
        currentAccount = null;
        currentAtmMenu = ACCOUNT;
    }

    private static void viewTransactionHistory() {
        currentAccount.printTransactionHistory();
    }

    private static void makeTransaction() {
        TransactionType type = UNDEFINED;
        while (type.equals(UNDEFINED)) {
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            printInputCursor();
            int transactionTypeInput = new Scanner(System.in).nextInt();
            type = switch (transactionTypeInput) {
                case 1 -> DEPOSIT;
                case 2 -> WITHDRAWAL;
                default -> {
                    printInvalidInput();
                    yield UNDEFINED;
                }
            };
        }
        System.out.println("Enter amount:");
        int amount = new Scanner(System.in).nextInt();
        Transaction transaction = currentAccount.makeTransaction(type, amount);
        transaction.printTransactionDetails();
    }

    private static void printInputCursor() {
        System.out.print("> ");
    }

    private static void doAccountOperation(int input) {
        if (input < 1 || input > 6) {
            printInvalidInput();
            return;
        }
        switch (input) {
            case 1 -> createAccount();
            case 2 -> deleteAccount();
            case 3 -> listAllAccounts();
        }
    }

    private static void listAllAccounts() {
        manager.printAllAccountDetails();
    }

    private static void deleteAccount() {
        List<BankAccount> allAccounts = manager.getAllAccounts();
        if (allAccounts.isEmpty()) {
            System.out.println("No accounts available to delete.");
            return;
        }
        System.out.println("Enter account number to delete:");
        for (int i = 0; i < allAccounts.size(); i++) {
            BankAccount account = allAccounts.get(i);
            System.out.println((i + 1) + ". " + account.getOwner() + " - " + account.getAccountNumber());
        }
        int userInput = new Scanner(System.in).nextInt();
        manager.deleteAccount(allAccounts.get(userInput - 1));
        System.out.println("Account deleted successfully.");
    }

    private static void createAccount() {
        System.out.println("Enter account owner name:");
        String owner = new Scanner(System.in).nextLine();
        currentAccount = manager.createAccount(owner);
        currentAtmMenu = TRANSACTION;
        System.out.println("Account created successfully.");
        currentAccount.printAccountDetails();
    }

    private static void printInvalidInput() {
        System.out.println("Invalid input. Please try again.");
    }

    private static void printAccountMenu() {
        System.out.println("\nChoose your ACCOUNT operation:");
        System.out.println("1. Create Account");
        System.out.println("2. Delete Account");
        System.out.println("3. List All Accounts");
        System.out.println("4. Search Account by Number");
        System.out.println("5. Search Account by Owner");
        System.out.println("6. Exit");
        printInputCursor();
    }

    private static void printTransactionMenu() {
        System.out.println("\nChoose your TRANSACTION operation:");
        System.out.println("1. Make Transaction");
        System.out.println("2. View Transaction History");
        System.out.println("3. Back to account operations");
        printInputCursor();
    }

    private static void printWelcome() {
        System.out.println("Welcome to Petunia's Bank INC.");
        System.out.println("===============================\n");
    }
}
