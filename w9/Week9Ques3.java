abstract class Account {
    private int Id;
    private String Account_holder_name;
    private String Address;
    protected double balance;

    public Account(int Id, String Account_holder_name, String Address) {
        this.Id = Id;
        this.Account_holder_name = Account_holder_name;
        this.Address = Address;
        this.balance = 0.0;
    }

    public void display() {
        System.out.println("Account Details:");
        System.out.println("ID: " + Id);
        System.out.println("Account Holder: " + Account_holder_name);
        System.out.println("Address: " + Address);
        System.out.println("Current Balance: $" + balance);
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: $" + amount);
    }

    public abstract void withdraw(double amount);
}

class Current extends Account {
    private double max_withdrawal_limit;

    public Current(int Id, String Account_holder_name, String Address, double max_withdrawal_limit) {
        super(Id, Account_holder_name, Address);
        this.max_withdrawal_limit = max_withdrawal_limit;
    }

    public void withdraw(double amount) {
        if (amount <= max_withdrawal_limit) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Exceeds maximum withdrawal limit of $" + max_withdrawal_limit);
        }
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Account Type: Current");
        System.out.println("Maximum Withdrawal Limit: $" + max_withdrawal_limit);
    }
}

public class Week9Ques3 {
    public static void main(String[] args) {
        Current currentAccount = new Current(2, "Jane Smith", "456 Elm Street", 1000.0);

        // Display account details
        currentAccount.display();

        // Deposit and withdraw from the accounts
        currentAccount.deposit(2000);
        currentAccount.withdraw(1500);
    }
}
