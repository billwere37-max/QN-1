public class BankAccount {

    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    // declares the checked exception - forces the caller to handle it
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Not enough balance to withdraw " + amount);
        }
        balance = balance - amount;
    }

    public double getBalance() {
        return balance;
    }
}
