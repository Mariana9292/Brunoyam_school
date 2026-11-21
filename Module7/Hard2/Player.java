public class Player {
    private String name;
    private String card;
    private int score;

    public Player(String name) {
        this.name = name;
        this.score = 0;
    }

    public String getName() {
        return name;
    }

    public String getCard() {
        return card;
    }

    public void setCard(String card) {
        this.card = card;
    }

    public int getScore() {
        return score;
    }

    public void addScore() {
        score++;
    }
}
