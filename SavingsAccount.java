public class SavingsAccount extends Account {

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    // savings account cannot go below zero
    @Override
    public boolean withdraw(double amount) {
        if (balance - amount < 0) {
            System.out.println("Withdraw refused, balance cannot go below 0");
            return false;
        }
        balance = balance - amount;
        return true;
    }

    // adds rate% of balance to balance
    public void addInterest(double rate) {
        double interest = balance * (rate / 100);
        balance = balance + interest;
    }
}
