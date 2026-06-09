interface Account {
    void deposit(double amount);
    void withdraw(double amount);

    static void aboutBank() {
        System.out.println("This is a bank account.");
    }
}

class Saving implements Account {
    double balance;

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
            System.out.println("Insufficient balance.");
        }
    }
}

class Current implements Account {
    double balance;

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
            System.out.println("Insufficient balance.");
        }
    }
}

public class w12q1 {
    public static void main(String[] args) {
        Saving savingAccount = new Saving();
        Current currentAccount = new Current();

        // About the bank
        Account.aboutBank();
        System.out.print("Saving account\t");
        // Saving account operations
        savingAccount.deposit(1000);
        savingAccount.withdraw(500);
        System.out.print("Current account\t");
        // Current account operations
        currentAccount.deposit(2000);
        currentAccount.withdraw(1500);
    }
}
