import java.util.Scanner;
public class Main {
    public static void main (String[] args) {
        Game game = new Game();
        Scanner scanner = new Scanner(System.in);
        int number;
        int counter = 0;
        game.generateNumber();
        System.out.println("Угадай число от 1 до 10: ");
        do {
            number = scanner.nextInt();
            counter++;
            if (game.checkNumber(number)) {
                System.out.println("Угадал!");
            } else {
                System.out.println(game.giveHint(number));
            }
        } while (!game.checkNumber(number));
        System.out.println("Количество попыток: " + counter);
        scanner.close();
    }
}
