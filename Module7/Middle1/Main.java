import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Thimble thimble = new Thimble();
        Player player = new Player();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите номер наперстка");
        int answer = scanner.nextInt();
        int realNumber = thimble.showNumberThimble();
        if (answer == realNumber) {

        } else {
            System.out.println("Вы не угадали!");
        }
        System.out.println("Ваш результат: " + player.getWinCounter());
    }
}