import java.util.Scanner;
public class Game {

    private Player player1;
    private Player player2;

    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.println(player1.getName() + ", загадайте слово:");
        String word = scanner.nextLine().toLowerCase();

        System.out.println("\n".repeat(30));

        int mistakes = 0;
        String guessed = "";

        while (mistakes < 6) {
            System.out.println("Введите букву:");
            char letter = scanner.nextLine().toLowerCase().charAt(0);

            if (guessed.contains(String.valueOf(letter))) {
                System.out.println("Эта буква уже была!");

                continue;
            }

            guessed += letter;

            if (word.contains(String.valueOf(letter))) {

                System.out.println("Правильно!");

            } else {

                System.out.println("Неправильно!");

                mistakes++; }

            boolean win = true;

            for (int i = 0; i < word.length(); i++) {

                if (!guessed.contains(String.valueOf(word.charAt(i)))) {

                    win = false; } }

            for (int i = 0; i < word.length(); i++) { char current = word.charAt(i);

                if (guessed.contains(String.valueOf(current)))

                {

                    System.out.print(current + " ");

                } else {

                    System.out.print("_ "); } }

            System.out.println();

            if (win) { System.out.println("Победил " + player2.getName()); player2.addPoint();
                break;
            }
        }

        if (mistakes == 6)

        {
            System.out.println("Вы проиграли!");

            System.out.println("Слово было: " + word);

            player1.addPoint();

        }

        System.out.println("Счёт:");

        System.out.println(player1.getName() + ": " + player1.getScore());

        System.out.println(player2.getName() + ": " + player2.getScore());
    }
}
