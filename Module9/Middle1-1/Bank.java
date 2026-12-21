public class Bank {

    private BankAccount[] accounts;

    public Bank(BankAccount[] accounts) {
        this.accounts = accounts;
    }

    public boolean transfer(int from, int to, double amount) {

        if (from < 0 || from >= accounts.length ||
                to < 0 || to >= accounts.length) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        if (accounts[from].withdraw(amount)) {
            accounts[to].deposit(amount);
            return true;
        }

        return false;
    }
}
