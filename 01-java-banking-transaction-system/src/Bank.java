import java.util.HashMap;
import java.util.Map;

public class Bank {
    private final Map<String, Account> accounts = new HashMap<>();
    public void addAccount(Account account) { if (accounts.containsKey(account.getAccountNumber())) throw new IllegalArgumentException("Account already exists."); accounts.put(account.getAccountNumber(), account); }
    public Account getAccount(String number) { Account a = accounts.get(number); if (a == null) throw new IllegalArgumentException("Account not found."); return a; }
    public void transfer(String from, String to, double amount) { getAccount(from).withdraw(amount); getAccount(to).deposit(amount); }
}
