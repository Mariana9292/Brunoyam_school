public class Car {
    String name;
    int price;

    public Car(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public void showInfo() {
        System.out.println("Автомобиль: " + name + ", цена: " + price);
    }
}