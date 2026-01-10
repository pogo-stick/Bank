import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AccountManager {
    private final List<BankAccount> accounts;
    private final Random random = new Random();

    public AccountManager() {
        this.accounts = new ArrayList<>();
    }

    public BankAccount createAccount(int balance) {
        String accountNumber = "SE" + random.nextInt(100000000);
        BankAccount account = new BankAccount(accountNumber, balance);
        accounts.add(account);
        return account;
    }

    private String generateAccountNumber() {
        String accountNumber;
        boolean exists;
        do {
            accountNumber = "S" + random.nextInt(100000000);
            String finalAccountNumber = accountNumber;
            exists = accounts.stream().anyMatch(account -> account.getAccountNumber().equals(finalAccountNumber));
        } while (exists);
        return accountNumber;
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }
}
