public class AccountTest {
    public static void main(String[] args) {
        // create two Account objects
        // account1 starts with >= 10000.0 balance
        // account2 starts with < 10000.0 balance to test the fee

        Account account1 = new Account("A111", "A B", 25000.0);
        Account account2 = new Account("A222", "C D", 8000.0);

        // display the initial balance of each account

        System.out.println("--- initial balance ---");
        System.out.printf("account 1 (%s) balance: $%.2f\n",
                account1.getAccountNumber(), account1.getBalance());
        System.out.printf("account 2 (%s) balance: $%.2f\n",
                account2.getAccountNumber(), account2.getBalance());

        System.out.println("\n--- processing transactions ---");

        // depositing $2000 in account1
        System.out.println("depositing $2000 into account 1...");
        account1.processDeposit(2000.0);

        // expected output: 25000 + 2000 = 27000

        // process a check of $1500 in account2
        System.out.println("processing check for $1500 from account 2...");
        account2.processCheck(1500);
        // expected output: $8000 < $10000 => 8000 - 15 (fee) = 7985
        //                  7985 - 1500 (check) = 6485

        System.out.println("\n--- final balances ---");
        System.out.printf("account 1 new balance: $%.2f\n", account1.getBalance());
        System.out.printf("account 2 new balance: $%.2f\n", account2.getBalance());
    }
}
