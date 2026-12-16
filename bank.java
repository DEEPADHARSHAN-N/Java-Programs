class BankAccount {
    int accNo;
    String name;
    double balance;

    BankAccount(int a, String n, double b) {
        accNo = a;
        name = n;
        balance = b;
    }
}

class SavingsAccount extends BankAccount {
    double interest;
    double minBalance;

    SavingsAccount(BankAccount b, double i, double m) {
        super(b.accNo, b.name, b.balance);
        interest = i;
        minBalance = m;
    }

    void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Withdrawal rejected");
        }
    }

    void addInterest() {
        balance = balance + (balance * interest / 100);
    }

    void display() {
        System.out.println("Account: " + accNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

public class bank {
    public static void main(String[] args) {

        BankAccount b = new BankAccount(101, "Deepak", 10000);

        SavingsAccount s = new SavingsAccount(b, 5, 2000);

        s.withdraw(3000);  // Successful
        s.withdraw(6000);  // Rejected

        s.addInterest();

        s.display();
    }
}