package tasks.generics;

public class Box <T> {
    private T item;

    public void put(T item) {
        this.item = item;
    }

    public T get() {
        return this.item;
    }

    public boolean isEmpty() {
        if (this.item == null) {
            return true;
        } else {
            return false;
        }
    }
}


//
//        1. Класс Box<T>
//
//Хранит один предмет любого типа:
//        - void put(T item) кладёт предмет
//  - T get() возвращает предмет
//  - boolean isEmpty() проверяет, пуста ли коробка