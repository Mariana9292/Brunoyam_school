public class BankAccount {

    private int balance;

    public BankAccount(int balance) {
        this.balance = balance;
    }


    public void pop(int money) {
        if (money > 0) {
            balance += money;
            System.out.println("Положено на счёт: " + money);
        }
    }


    public void push(int money) {
        if (money <= 0) {
            System.out.println("Сумма должна быть больше 0");
        } else if (money > balance) {
            System.out.println("Недостаточно средств для перевода!");
        } else {
            balance -= money;
            System.out.println("Снято со счёта: " + money);
        }
    }


    public void showBalance() {
        System.out.println("Текущий баланс: " + balance);
    }
}