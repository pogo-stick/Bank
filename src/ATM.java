import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ATM {
    private static AccountManager manager = new AccountManager();
    public static List<BankAccount> accounts = new ArrayList<BankAccount>();


    static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            manager.createAccount(0);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the ATM!\nPlease select an option:");
        System.out.println("\n1. Make a Transaction\n2. Check Balance\n3. View Transactions\n4. Exit\n");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1: {
                handleTransaction(scanner);
                break;
            }
            case 2: {
                checkBalance(scanner);
                break;
            }
            case 3: {
                viewTransactions(scanner);
            }
            case 4: {
                System.out.println("Thank you for using the ATM!");
                System.exit(0);
                break;
            }
        }
    }

    private static void viewTransactions(Scanner scanner) {
        for (BankAccount account : accounts) {
            System.out.println("Please enter the account number you would like to view the transactions for:");
            String accountNumber = scanner.next();

            boolean found = false;
            for (BankAccount bankAccount : accounts) {
                if (bankAccount.getAccountNumber().equals(accountNumber)) {
                    bankAccount.printTransactions();
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Account not found!");
            }
        }
    }

    private static void checkBalance(Scanner scanner) {
        System.out.println("Please enter the account number you would like to check the balance of:");
        String accountNumber = scanner.next();

        boolean found = false;
        for (BankAccount account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                System.out.println("Your balance is: " + account.getBalance() + " $");
                found = true;
                break;
            }
            if (!found) {
                System.out.println("Account not found!");
            }
        }
    }

    private static void handleTransaction(Scanner scanner) {
        System.out.println("Please choose which type of transaction you would like to make. \n1. Deposit\n2. Withdrawal\n");
        if (scanner.nextInt() == 1) {
            System.out.println("Please enter the account number you would like to deposit to:");
            String accountNumber = scanner.next();
            System.out.println("Please enter the amount you would like to deposit:");
            int amount = scanner.nextInt();
            for (BankAccount account : accounts) {
                account.deposit(amount);
            }
        } else {
            System.out.println("Please enter the account number you would like to withdraw from:");
            String accountNumber = scanner.next();
            System.out.println("Please enter the amount you would like to withdraw:");
            int amount = scanner.nextInt();
            for (BankAccount account : accounts) {
                account.withdraw(amount);
                if (account.getBalance() < 0) {
                    System.out.println("Insufficient funds!");
                }
            }
        }
    }

}

