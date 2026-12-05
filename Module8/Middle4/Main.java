//Слово 'super' нужно для обращения к родительскому классу. В нашем примере super(name) передаёт имя собаки в конструктор класса Animal.
// public interface Dog extends Mammal, Animal { Это интерфейсы, а не обычные классы. В Java один интерфейс может наследовать сразу несколько других интерфейсов.


interface Animal {
    void eat();
}

interface Mammal {
    void sleep();
}

interface Dog extends Animal, Mammal {
    void bark();
}

class MyDog implements Dog {

    public void eat() {
        System.out.println("Собака кушает");
    }

    public void sleep() {
        System.out.println("Собака спит");
    }

    public void bark() {
        System.out.println("Собака лает");
    }
}

public class Main {
    public static void main(String[] args) {

        MyDog dog = new MyDog();

        dog.eat();
        dog.sleep();
        dog.bark();
    }
}

//Родительский класс Animal и дочерний класс Dog.
//extends - собака наследует свойства животного.
//super(name) - передаю имя в конструктор родительского класса.
//Java не поддерживает множественное наследование классов, но поддерживает наследование нескольких интерфейсов.
