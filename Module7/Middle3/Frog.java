public class Frog {
    private int jumpCount;

    public Frog() {
        jumpCount = 0;
    }

    public int generateNumber() {
        return (int) (Math.random() * 6) + 1;
    }
    public void jump () {
        jumpCount++;
    }
    public  int getJumpCount() {
        return jumpCount;
    }
}


