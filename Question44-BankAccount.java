public class BankAccount {
    public String accountHolder;
    public double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void displayBalance() {
        System.out.printf("%s's Balance: %.2f%n", accountHolder, balance);
    }
}
