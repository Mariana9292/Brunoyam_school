import java.util.ArrayList;
import java.util.List;

public class Bank {

    private double maxBalance;
    private List<BankAccount> accounts;

    public Bank(double maxBalance) {
        this.maxBalance = maxBalance;
        this.accounts = new ArrayList<>();
    }

    public BankAccount createAccount() {
        BankAccount account = new BankAccount();
        accounts.add(account);
        return account;
    }

    private double getTotalBalance() {
        double total = 0;

        for (BankAccount account : accounts) {
            total += account.getBalance();
        }

        return total;
    }

    public void deposit(BankAccount account, double amount) {
        if (amount <= 0) {
            return;
        }

        if (getTotalBalance() + amount <= maxBalance) {
            account.deposit(amount);
        } else {
            System.out.println("Превышен максимальный баланс банка!");
        }
    }

    public void transfer(BankAccount from, BankAccount to, double amount) {
        if (amount <= 0 || from == to) {
            return;
        }

        if (from.getBalance() >= amount) {
            from.withdraw(amount);
            to.deposit(amount);
        } else {
            System.out.println("Недостаточно денег на счёте!");
        }
    }
}