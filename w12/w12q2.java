interface Account {
    void deposit(double amount);
    void withdraw(double amount);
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

    public void takeLoan(double amount) {
        System.out.println("Loan of $" + amount + " taken from Saving account.");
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

public class w12q2 {
    public static void main(String[] args) {
        Saving savingAccount = new Saving();
        Current currentAccount = new Current();

        // Saving account operations
        savingAccount.deposit(1000);
        savingAccount.takeLoan(500);
        savingAccount.withdraw(300);

        // Current account operations
        currentAccount.deposit(2000);
    }
}
