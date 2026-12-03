class Account {
    private double balance; // Data hiding: bahar se direct access nahi

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class Main{
    public static void main(String[] args) {
        Account acc = new Account();
        acc.deposit(40.0);
        System.out.println(acc.getBalance());
        
    }
}