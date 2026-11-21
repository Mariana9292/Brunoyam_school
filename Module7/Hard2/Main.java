import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите имя первого игрока:");
        String name1 = scanner.nextLine();

        System.out.println("Введите имя второго игрока:");
        String name2 = scanner.nextLine();

        Player player1 = new Player(name1);
        Player player2 = new Player(name2);

        Game game = new Game(player1, player2);

        game.startGame();
    }
}