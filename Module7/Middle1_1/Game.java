public class Game {
    private int secretNumber;

    public int generateNumber() {
        secretNumber = (int) (Math.random() * 10) + 1;
        return secretNumber;
    }

    public boolean checkNumber(int guess) {
        return guess == secretNumber;
    }

    public String giveHint(int guess) {
        if (guess < secretNumber) {
            return "Загаданное число больше!";

        } else if (guess > secretNumber) {
            return "Загаданное число меньше!";

        } else {
            return "Ты угадал!";
        }
    }
}