import java.util.Scanner;
public class Game {
    private Player player1;
    private Player player2;

    private Scanner scanner = new Scanner(System.in);

    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }

    public String chooseCard(Player player) {
        String card;

        System.out.println(player.getName() + ", выбери карту:");
        System.out.println("камень, ножницы, бумага или колодец");
        card = scanner.nextLine().toLowerCase();

        while (!card.equals("камень") && !card.equals("ножницы") && !card.equals("бумага") && !card.equals("колодец")) {

            System.out.println("Такой карты нет! Попробуй ещё раз:");
            card = scanner.nextLine().toLowerCase(); }
        player.setCard(card);

        return card;
    }
    public void checkWinner() {

        String card1 = player1.getCard();

        String card2 = player2.getCard();

        System.out.println(player1.getName() + ": " + card1);

        System.out.println(player2.getName() + ": " + card2);

        if (card1.equals(card2)) {

            System.out.println("Ничья!"); }

        else if ( (card1.equals("камень") && card2.equals("ножницы")) || (card1.equals("ножницы") && card2.equals("бумага")) || (card1.equals("бумага") && card2.equals("камень")) || (card1.equals("бумага") && card2.equals("колодец")) || (card1.equals("колодец") && card2.equals("ножницы")) || (card1.equals("колодец") && card2.equals("камень")) )
        {
            System.out.println("Победил " + player1.getName() + "!");

            player1.addScore();
        }

        else { System.out.println("Победил " + player2.getName() + "!");
            player2.addScore();
        }
    }
    public void startGame()
    {
        for (int i = 1; i <= 5; i++) {
            System.out.println("\nРаунд " + i); chooseCard(player1);
            chooseCard(player2); checkWinner();
        }

        System.out.println(player1.getName() + ": " + player1.getScore());

        System.out.println(player2.getName() + ": " + player2.getScore());

        if (player1.getScore() > player2.getScore())
        {

            System.out.println("Победитель игры: " + player1.getName());
        }

        else if (player2.getScore() > player1.getScore())

        {

            System.out.println("Победитель игры: " + player2.getName());
        }

        else { System.out.println("В игре ничья!");
        }
    }
}
