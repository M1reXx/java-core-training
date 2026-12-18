package tasks.generics;

public class NumberBox <T extends Number> extends Box<T> {
    public double doubled() {
        T doubled = get();
        return doubled.doubleValue() * 2;
    }
}


//  2. Класс NumberBox<T extends Number>
//
//Наследуется от Box<T> и добавляет метод:
//        - double doubled() возвращает число из коробки, умноженное на 2