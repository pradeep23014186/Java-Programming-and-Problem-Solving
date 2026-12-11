public class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double openingBalance) {
        this.accountHolder = accountHolder;
        this.balance = Math.max(0, openingBalance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Invalid amount or insufficient balance");
        }
    }

    public void displayBalance() {
        System.out.println(accountHolder + "'s balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Arun", 1000);
        account.deposit(500);
        account.withdraw(200);
        account.displayBalance();
    }
}
