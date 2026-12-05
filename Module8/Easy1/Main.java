//1. Что такое наследование в Java? Для чего оно используется? Наследование — это механизм, который позволяет одному классу получать поля и методы другого класса. Используется для повторного использования кода и создания иерархии классов.
//2. Что значит переопределить метод? Переопределить метод — значит создать в дочернем классе свою реализацию метода родительского класса с такой же сигнатурой.
//3. Сколько «родителей» может быть у класса? В Java класс может наследоваться только от одного класса, то есть иметь одного родителя. Но он может реализовывать несколько интерфейсов.
//4. Что такое аннотация? Для чего нужна аннотация @Override? Что будет, если убрать данную аннотацию над переопределённым методом? Аннотация — это специальная пометка в коде, которая передаёт дополнительную информацию компилятору или инструментам. @Override указывает, что метод переопределяет метод родительского класса или интерфейса. Если убрать аннотацию, программа продолжит работать, если метод переопределён правильно. Аннотация нужна для проверки компилятором правильности переопределения.
//5. Какие особенности есть у класса Object? Object — это главный родительский класс в Java. От него наследуются все классы (напрямую или косвенно).Основные методы: toString() — возвращает строковое представление объекта.equals() — сравнивает объекты.hashCode() — возвращает хеш-код объекта.getClass() — возвращает информацию о классе объекта.wait(), notify(), notifyAll() — используются для взаимодействия потоков.
//6. Почему класс public final class String помечен как final? final запрещает наследование от класса String. Это сделано для обеспечения безопасности, неизменяемости строк и надёжной работы Java. Объекты String нельзя изменить после создания.
//7) Если в Java нет множественного наследования, то почему возможна конструкция public interface A extends B, C?
//Потому что здесь используются интерфейсы. В Java один интерфейс может наследовать сразу несколько других интерфейсов.

abstract class Animal {

    public abstract void walk();
    public abstract void say();
}

class Giraffe extends Animal {

    @Override
    public void walk() {
        System.out.println("Жираф ходит на длинных ногах");
    }

    @Override
    public void say() {
        System.out.println("Жираф издаёт звуки");
    }
}

class Lion extends Animal {

    @Override
    public void walk() {
        System.out.println("Лев ходит");
    }

    @Override
    public void say() {
        System.out.println("Лев рычит: Ррр!");
    }
}

class Tiger extends Animal {

    @Override
    public void walk() {
        System.out.println("Тигр крадётся");
    }

    @Override
    public void say() {
        System.out.println("Тигр рычит: Ррр!");
    }
}

class Penguin extends Animal {

    @Override
    public void walk() {
        System.out.println("Пингвин переваливается при ходьбе");
    }

    @Override
    public void say() {
        System.out.println("Пингвин издаёт звуки");
    }
}

public class Main {

    public static void main(String[] args) {

        Animal[] animals = new Animal[10];
        animals[0] = new Giraffe();
        animals[1] = new Lion();
        animals[2] = new Tiger();
        animals[3] = new Penguin();
        animals[4] = new Lion();
        animals[5] = new Giraffe();
        animals[6] = new Penguin();
        animals[7] = new Tiger();
        animals[8] = new Lion();
        animals[9] = new Penguin();

        System.out.println("Наш зоопарк:");

        for (Animal animal : animals) {
            animal.say();
            animal.walk();
            System.out.println("--------------------");
        }
    }
}

