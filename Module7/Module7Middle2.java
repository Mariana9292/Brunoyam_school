import java.util.Scanner;
public class Module7Middle2 {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        int computerChoice = (int) Math.random() * 3;
System.out.print ("Введите число (0 - Камень, 1 - Ножницы, 2 - Бумага): ");
int playerChoice = scanner.nextInt();

if (playerChoice == computerChoice) {

    System.out.println("Ничья!");

} else if ((playerChoice == 0 && computerChoice == 1) || (playerChoice == 1 && computerChoice == 2) || (playerChoice == 2 && computerChoice == 0))
        {
            System.out.println("Ты победил!");

        } else {
    System.out.println("Компьютер победил!");
        }
        scanner.close();
    }
}
