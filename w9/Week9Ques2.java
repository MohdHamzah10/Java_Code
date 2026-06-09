abstract class Account {
    private int Id;
    private String Account_holder_name;
    private String Address;

    public Account(int Id, String Account_holder_name, String Address) {
        this.Id = Id;
        this.Account_holder_name = Account_holder_name;
        this.Address = Address;
    }

    // Abstract deposit method
    public abstract void deposit(double amount);

    // Abstract withdraw method
    public abstract void withdraw(double amount);
}

// Example concrete subclass
class SavingsAccount extends Account {
    private double balance;

    public SavingsAccount(int Id, String Account_holder_name, String Address, double initialBalance) {
        super(Id, Account_holder_name, Address);
        this.balance = initialBalance;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: $" + amount);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Insufficient balance to withdraw $" + amount);
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class Week9Ques2 {
    public static void main(String[] args) {
        SavingsAccount savingsAccount = new SavingsAccount(1, "John Doe", "123 Main Street", 1000.0);

        // Deposit and withdraw from the savings account
        savingsAccount.deposit(500);
        savingsAccount.withdraw(200);
        savingsAccount.withdraw(1500); // Should result in insufficient balance

        System.out.println("Account Balance: $" + savingsAccount.getBalance());
    }
}
