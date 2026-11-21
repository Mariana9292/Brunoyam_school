public class Main {
    public static void main(String[] args) {
        Player player1 = new Player("Игрок 1");
        Player player2 = new Player("Игрок 2");

        Game game = new Game(player1, player2);

        game.start();
    }
}
