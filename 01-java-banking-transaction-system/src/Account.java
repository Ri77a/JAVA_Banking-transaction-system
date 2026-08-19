import java.util.ArrayList;
import java.util.List;

public class Account {
    private final String accountNumber;
    private final String owner;
    private double balance;
    private final List<String> transactions = new ArrayList<>();

    public Account(String accountNumber, String owner, double openingBalance) {
        if (openingBalance < 0) throw new IllegalArgumentException("Opening balance cannot be negative.");
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = openingBalance;
        transactions.add("Opening balance: R" + String.format("%.2f", openingBalance));
    }

    public void deposit(double amount) { validate(amount); balance += amount; transactions.add("Deposit: +R" + String.format("%.2f", amount)); }
    public void withdraw(double amount) { validate(amount); if (amount > balance) throw new IllegalArgumentException("Insufficient funds."); balance -= amount; transactions.add("Withdrawal: -R" + String.format("%.2f", amount)); }
    private void validate(double amount) { if (amount <= 0) throw new IllegalArgumentException("Amount must be greater than zero."); }
    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    public List<String> getTransactions() { return List.copyOf(transactions); }
    public String toString() { return accountNumber + " | " + owner + " | Balance: R" + String.format("%.2f", balance); }
}
