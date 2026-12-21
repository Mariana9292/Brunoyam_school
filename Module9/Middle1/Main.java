public class Main {
    public static void main(String[] args) {

        BankAccount bankAccount = new BankAccount(1000);

        bankAccount.showBalance();

        bankAccount.pop(500);
        bankAccount.showBalance();

        bankAccount.push(8000);
        bankAccount.showBalance();

        bankAccount.push(300);
        bankAccount.showBalance();
    }
}