package oop;

public class main {
    static void main() {
        Dog dog = new Dog("dog");
        Cat cat = new Cat("cat");
        Animal animal = new Animal("animal");

        Animal[] animals = {dog, cat, animal};

        for (int i = 0; i < animals.length; i++) {
            animals[i].sound();
        }
    }
}
