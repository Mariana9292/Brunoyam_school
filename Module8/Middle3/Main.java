import java.util.Scanner;
abstract class Exercises {

    public abstract double calculateCaloriesPerMinute();
    public double calculateCalories(int minutes) {
        return calculateCaloriesPerMinute() * minutes;
    }
}


class Running extends Exercises {

    @Override
    public double calculateCaloriesPerMinute() {
        return 10;
    }
}

class JumpingRope extends Exercises {

    @Override
    public double calculateCaloriesPerMinute() {
        return 12;
    }
}

class Swimming extends Exercises {

    @Override
    public double calculateCaloriesPerMinute() {
        return 8;
    }
}

class Cycling extends Exercises {

    @Override
    public double calculateCaloriesPerMinute() {
        return 7;
    }
}

class WorkoutCalculator {

    public void calculate(Exercises exercise, int minutes) {

        if (minutes <= 0) {
            System.out.println("Время тренировки должно быть больше нуля.");
            return;
        }

        double calories = exercise.calculateCalories(minutes);

        System.out.println("Время тренировки: " + minutes + " минут");
        System.out.println("Потрачено калорий: " + calories + " ккал");
    }
}


public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        WorkoutCalculator calculator = new WorkoutCalculator();

        System.out.println("==== КАЛЬКУЛЯТОР ДОМАШНИХ ТРЕНИРОВОК ====");
        System.out.println("Выберите упражнение:");
        System.out.println("1. Бег");
        System.out.println("2. Прыжки на скакалке");
        System.out.println("3. Плавание");
        System.out.println("4. Велосипед");

        System.out.print("Ваш выбор: ");
        int choice = scanner.nextInt();

        System.out.print("Введите время тренировки в минутах: ");
        int minutes = scanner.nextInt();

        Exercises exercise;

        switch (choice) {
            case 1:
                exercise = new Running();
                break;

            case 2:
                exercise = new JumpingRope();
                break;

            case 3:
                exercise = new Swimming();
                break;

            case 4:
                exercise = new Cycling();
                break;

            default:
                System.out.println("Неверный выбор упражнения!");
                scanner.close();
                return;
        }

        calculator.calculate(exercise, minutes);

        scanner.close();
    }
}