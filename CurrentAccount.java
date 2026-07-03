public class CurrentAccount extends Account {

    private double overdraftLimit;

    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    // can go negative but only up to overdraft limit
    @Override
    public boolean withdraw(double amount) {
        if (balance - amount < -overdraftLimit) {
            System.out.println("Withdraw refused, exceeds overdraft limit");
            return false;
        }
        balance = balance - amount;
        return true;
    }
}
