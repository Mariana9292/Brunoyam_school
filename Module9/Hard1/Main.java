public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank(1000);

        BankAccount account1 = bank.createAccount();
        BankAccount account2 = bank.createAccount();

        bank.deposit(account1, 400);
        bank.deposit(account2, 400);

        System.out.println("Счёт 1: " + account1.getBalance());
        System.out.println("Счёт 2: " + account2.getBalance());

        bank.transfer(account1, account2, 200);

        System.out.println("После перевода:");

        System.out.println("Счёт 1: " + account1.getBalance());
        System.out.println("Счёт 2: " + account2.getBalance());
    }
}