// abstract class - cannot be used directly, must be extended
public abstract class Account implements Statement {

    // protected so subclasses can access directly
    protected String accountNumber;
    protected double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void deposit(double amount) {
        balance = balance + amount;
    }

    // abstract method - each account type must decide its own withdraw rules
    public abstract boolean withdraw(double amount);

    // simple statement showing acc number and balance
    @Override
    public String generateStatement() {
        return "Account No: " + accountNumber + " | Balance: " + balance;
    }
}
