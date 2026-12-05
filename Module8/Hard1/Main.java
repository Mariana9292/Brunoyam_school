public class Main {
    public static void main(String[] args) {

        DealerCenter center = new DealerCenter();


        center.addCar(new Car("BMW", 3000000));
        center.addCar(new Car("Toyota", 2000000));
        center.addCar(new Car("Трактор", 5000000));
        center.addCar(new Car("Лада", 800000));

        System.out.println();


        center.showCars();

        System.out.println();


        center.showExpensiveCar();

        System.out.println();


        center.showCheapCar();

        System.out.println();


        center.sellCar("BMW");


        center.sellCar("Mercedes");

        System.out.println();


        center.showCars();
    }
}
