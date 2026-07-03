import java.util.ArrayList;
import java.util.List;

public class Customer {

    private String name;
    private List<Account> accounts;

    public Customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    // sum of all account balances for this customer
    public double totalWorth() {
        double total = 0;
        for (Account acc : accounts) {
            total = total + acc.getBalance();
        }
        return total;
    }

    public static void main(String[] args) {
        Customer john = new Customer("John Mukasa");

        SavingsAccount sav = new SavingsAccount("SAV001", 100000);
        CurrentAccount cur = new CurrentAccount("CUR001", 50000, 20000);

        john.addAccount(sav);
        john.addAccount(cur);

        sav.addInterest(5); // add 5% interest
        cur.withdraw(60000); // will use overdraft

        System.out.println(sav.generateStatement());
        System.out.println(cur.generateStatement());
        System.out.println("Total worth of " + john.name + ": " + john.totalWorth());
    }
}
