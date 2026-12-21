public class Main {

    public static void main(String[] args) {

        Parking parking = new Parking(20);

        for (int i = 1; i <= 21; i++) {
            Car car = new Car("A" + i);
            parking.push(car);
        }

        parking.pop();

        Car newCar = new Car("A22");
        parking.push(newCar);
    }
}