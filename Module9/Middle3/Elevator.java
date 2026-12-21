public class Elevator {

    private Cargo[] cargos;
    private double totalWeight;
    private boolean isEnable;

    private final double MAX_WEIGHT = 500;
    private int count;

    public Elevator(int capacity) {
        cargos = new Cargo[capacity];
        totalWeight = 0;
        count = 0;
        isEnable = true;
    }

    public void add(Cargo cargo) {

        if (count >= cargos.length) {
            System.out.println("В лифте нет свободного места для груза!");
            return;
        }

        if (totalWeight + cargo.getWeight() <= MAX_WEIGHT) {
            cargos[count] = cargo;
            totalWeight += cargo.getWeight();
            count++;

            isEnable = true;

            System.out.println("Груз добавлен. Вес: " + cargo.getWeight() + " кг");
        } else {
            isEnable = false;
            System.out.println("Превышена грузоподъёмность лифта!");
        }
    }

    public void push() {

        if (isEnable && count > 0) {
            System.out.println("Лифт едет!");
        } else {
            System.out.println("Лифт не может ехать!");
        }
    }

    public void pop() {

        if (count > 0) {
            for (int i = 0; i < count; i++) {
                System.out.println("Выгружен груз весом: "
                        + cargos[i].getWeight() + " кг");

                cargos[i] = null;
            }

            count = 0;
            totalWeight = 0;
            isEnable = true;

            System.out.println("Лифт свободен!");
        } else {
            System.out.println("Лифт пустой!");
        }
    }
}
