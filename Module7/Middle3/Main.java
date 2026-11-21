public class Main {
public static void main (String[] args) {
    Frog frog1 = new Frog();
    Frog frog2 = new Frog();
    while (frog1.getJumpCount() < 30 && frog2.getJumpCount() < 30) {
        int dice = frog1.generateNumber();
        for (int i = 0; i < dice; i++){
            frog1.jump();
        }
        System.out.println("Лягушка 1: " + frog1.getJumpCount());

        if (frog1.getJumpCount() >= 30) {
            System.out.println("Победила первая лягушка!");
            break;
        }
        dice = frog2.generateNumber();
        for (int i = 0; i < dice; i++) {
            frog2.jump();
        }
        System.out.println("Лягушка 2: " + frog2.getJumpCount());

        if (frog2.getJumpCount() >= 30) {

            System.out.println("Победила вторая лягушка!");

            break;
        }
    }
}
}
