public class Main {

    public static void main(String[] args) {

        BankAccount account1 = new BankAccount(1000);
        BankAccount account2 = new BankAccount(500);
        BankAccount account3 = new BankAccount(200);

        BankAccount[] accounts = {
                account1, account2, account3
        };

        Bank bank = new Bank(accounts);


        System.out.println(bank.transfer(0, 1, 300));


        System.out.println(bank.transfer(1, 2, 2000));

        System.out.println("Счёт 1: " + account1.getBalance());
        System.out.println("Счёт 2: " + account2.getBalance());
        System.out.println("Счёт 3: " + account3.getBalance());
    }
}