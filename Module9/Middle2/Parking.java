public class Parking {

    private Car[] cars;
    private int count;

    public Parking(int capacity) {
        cars = new Car[capacity];
        count = 0;
    }

    public void push(Car car) {
        if (count < cars.length) {
            cars[count] = car;
            count++;
            System.out.println("Машина " + car.getNumber() + " заехала на парковку.");
        } else {
            System.out.println("Парковка заполнена! Мест нет.");
        }
    }

    public void pop() {
        if (count > 0) {
            Car car = cars[count - 1];
            cars[count - 1] = null;
            count--;
            System.out.println("Машина " + car.getNumber() + " уехала с парковки.");
        } else {
            System.out.println("Парковка пустая!");
        }
    }
}