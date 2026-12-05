import java.util.ArrayList;
public class DealerCenter {

    ArrayList<Car> cars = new ArrayList<>();


    public void addCar(Car car) {
        cars.add(car);
        System.out.println("Автомобиль добавлен: " + car.name);
    }


    public void sellCar(String name) {
        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).name.equals(name)) {
                System.out.println("Автомобиль продан: " + name);
                cars.remove(i);
                return;
            }
        }

        System.out.println("Такого автомобиля нет в наличии!");
    }


    public void showCars() {
        if (cars.isEmpty()) {
            System.out.println("Автомобилей нет!");
            return;
        }

        System.out.println("Все автомобили в центре:");

        for (Car car : cars) {
            car.showInfo();
        }
    }


    public void showExpensiveCar() {
        if (cars.isEmpty()) {
            System.out.println("Автомобилей нет!");
            return;
        }

        Car expensive = cars.get(0);

        for (Car car : cars) {
            if (car.price > expensive.price) {
                expensive = car;
            }
        }

        System.out.println("Самый дорогой автомобиль:");
        expensive.showInfo();
    }


    public void showCheapCar() {
        if (cars.isEmpty()) {
            System.out.println("Автомобилей нет!");
            return;
        }

        Car cheap = cars.get(0);

        for (Car car : cars) {
            if (car.price < cheap.price) {
                cheap = car;
            }
        }

        System.out.println("Самый дешёвый автомобиль:");
        cheap.showInfo();
    }
}