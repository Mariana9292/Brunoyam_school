import java.util.ArrayList;
import java.util.List;

class Product {
    private String name;
    private int volume;

    public Product(String name, int volume) {
        this.name = name;
        this.volume = volume;
    }

    public String getName() {
        return name;
    }
    public int getVolume() {
        return volume;
    }
}


class Sausage extends Product {
    public Sausage(int volume) {
        super("Колбаса", volume);
    }
}

class Bread extends Product {
    public Bread(int volume) {
        super("Хлеб", volume);
    }
}

class Milk extends Product {
    public Milk(int volume) {
        super("Молоко", volume);
    }
}

class Cheese extends Product {
    public Cheese(int volume) {
        super("Сыр", volume);
    }
}


class Fridge {
    private int maxVolume;
    private int currentVolume;
    private List<Product> products = new ArrayList<>();

    public Fridge(int maxVolume) {
        this.maxVolume = maxVolume;
        this.currentVolume = 0;
    }


    public void addProduct(Product product) {
        if (currentVolume + product.getVolume() > maxVolume) {
            System.out.println("Объём холодильника превышен! " + product.getName() + " не помещается.");

        } else {
            products.add(product);
            currentVolume += product.getVolume();

            System.out.println(product.getName()  + " добавлен в холодильник. Объём: " + product.getVolume());
        }
    }


    public void showProducts() {
        System.out.println("\nПродукты в холодильнике:");

        for (Product product : products) {
            System.out.println(product.getName() + " — " + product.getVolume());
        }
    }


    public void showVolume() {
        System.out.println("\nЗанято: " + currentVolume);
        System.out.println("Свободно: " + (maxVolume - currentVolume));
        System.out.println("Общий объём: " + maxVolume);
    }
}


public class Main {
    public static void main(String[] args) {

        Fridge fridge = new Fridge(100);

        fridge.addProduct(new Sausage(20));
        fridge.addProduct(new Bread(10));
        fridge.addProduct(new Milk(15));
        fridge.addProduct(new Cheese(25));
        fridge.addProduct(new Bread(10));
        fridge.addProduct(new Milk(20));
        fridge.addProduct(new Sausage(15));

        fridge.showProducts();
        fridge.showVolume();
    }
}