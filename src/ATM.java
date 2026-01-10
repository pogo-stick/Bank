import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ATM {
    public static List<BankAccount> accounts = new ArrayList<BankAccount>();

    public static void addAccount(String accountNumber, int initialBalance, int currentBalance, String transactionLog) {
        BankAccount newAccount = new BankAccount(accountNumber, initialBalance, currentBalance, transactionLog);
        accounts.add(newAccount);
    }

    public static void main(String[] args) {
        addAccount("SE125454626", 0, 0, "");
        addAccount("SE125454627", 0, 0, "");
        addAccount("SE125454628", 0, 0, "");
        addAccount("SE125454629", 0, 0, "");
        addAccount("SE125454630", 0, 0, "");
        addAccount("SE125454631", 0, 0, "");
        addAccount("SE125454632", 0, 0, "");
        addAccount("SE125454633", 0, 0, "");
        addAccount("SE125454634", 0, 0, "");
        addAccount("SE125454635", 0, 0, "");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the ATM!\nPlease select an option:");
        System.out.println("\n1. Make a Transaction\n2. Check Balance\n3. View Transactions\n4. Exit\n");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1: {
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
                        if (account.getCurrentBalance() < 0) {
                            System.out.println("Insufficient funds!");
                        }
                    }
                }
                break;
            }
            case 2: {
                for (BankAccount account : accounts) {
                    System.out.println("Please enter the account number you would like to check the balance of:");
                    String accountNumber = scanner.next();
                    System.out.println("Balance for account " + account.getAccountNumber() + ": " + account.getCurrentBalance());
                }
                break;
            }
            case 3: {
                for (BankAccount account : accounts) {
                    System.out.println("Please enter the account number you would like to view the transactions for:");
                    String accountNumber = scanner.next();
                    System.out.println(account.transactionLog);
                    if (account.transactionLog.isEmpty()) {
                        System.out.println("No transactions found.");
                    }
                }
            }
            case 4: {
                System.out.println("Thank you for using the ATM!");
                System.exit(0);
                break;
            }
        }
    }


}
