public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.accountHolder = "Grace";
        account.balance = 500.0;

        account.displayBalance();
        account.deposit(250.0);
        account.displayBalance();
    }
}
