public class Account {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public Account(String accNumber,  String accHolder, double bal) {
        this.accountNumber = accNumber;
        this.accountHolder = accHolder;
        this.balance = bal;
    }

    // gets the balance of the current account
    public double getBalance() {
        return this.balance;
    }

    public String getAccountNumber() {
        return this.accountNumber;
    }

    // adds an amount to the current balance
    public void processDeposit(double amount) {
        this.balance += amount;
    }

    // subtracts the amount of the check from the current balance.
    // overdrafts are allowed, so the balance can become negative.
    // however, if the balance is less than 10000 before the check is processed, 15 is
    // charged for each check
    public void processCheck(double amount) {
        // check for condition before subtracting the check amount
        if (this.balance < 10000.0) {
            System.out.println("applying overdraft fee");
            this.balance -= 15.0;
        }

        // subtract check amount
        this.balance -= amount;
    }
}
