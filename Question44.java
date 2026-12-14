public class Question44 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.accountHolder = "John Doe";
        account.balance = 500.00;

        account.displayBalance();
        account.deposit(250.50);
        account.displayBalance();
    }
}
