import java.math.BigDecimal;

class Account {
    private int Id;
    private String Account_holder_name;
    private String Address;

    public Account(int Id, String Account_holder_name, String Address) {
        this.Id = Id;
        this.Account_holder_name = Account_holder_name;
        this.Address = Address;
    }

    public void deposit(double amount) {
        // Perform deposit operation here
        System.out.println("Deposited: $" + amount);
    }

    public void withdraw(double amount) {
        // Perform withdrawal operation here
        System.out.println("Withdrawn: $" + amount);
    }

    public static double calculateSimpleInterest(double principal, double rate, int time) {
        // Simple Interest formula: SI = (P * R * T) / 100
        double simpleInterest = (principal * rate * time) / 100;
        return simpleInterest;
    }

    public static double calculateCompoundInterest(double principal, double rate, int time) {
        // Compound Interest formula: A = P(1 + r/n)^(nt) - P
        double n = 12; // Number of times interest is compounded per year (assuming monthly)
        double compoundInterest = principal * Math.pow(1 + (rate / (n * 100)), n * time) - principal;
        return compoundInterest;
    }
}

public class Week9Ques1 {
    public static void main(String[] args) {
        Account account = new Account(1, "John Doe", "123 Main Street");
        
        // Deposit and withdraw from the account
        account.deposit(1000);
        account.withdraw(500);

        // Calculate simple interest
        double principal = 1000;
        double rate = 5.0;
        int time = 2;
        double simpleInterest = Account.calculateSimpleInterest(principal, rate, time);
        System.out.println("Simple Interest: $" + simpleInterest);

        // Calculate compound interest
        double compoundInterest = Account.calculateCompoundInterest(principal, rate, time);
        System.out.println("Compound Interest: $" + compoundInterest);
    }
}
