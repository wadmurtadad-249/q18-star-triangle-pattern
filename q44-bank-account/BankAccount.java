public class BankAccount {
    public String accountHolder;
    public double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void displayBalance() {
        System.out.println(accountHolder + " balance: " + balance);
    }
}
