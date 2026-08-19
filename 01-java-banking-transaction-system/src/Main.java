public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Account alice = new Account("ACC1001", "Alice", 5000);
        Account bob = new Account("ACC1002", "Bob", 2500);
        bank.addAccount(alice); bank.addAccount(bob);
        bank.transfer("ACC1001", "ACC1002", 750);
        alice.deposit(1000);
        System.out.println(alice); System.out.println(bob);
        System.out.println("\nAlice transaction history:");
        alice.getTransactions().forEach(System.out::println);
    }
}
