package tasks.collections;

import java.util.LinkedList;
import java.util.List;

public class Clinic {
    List<String> queue = new LinkedList<>();

    static void main() {
        Clinic clinic = new Clinic();

        clinic.add("Anna");
        clinic.add("Petya");
        clinic.addUrgent("Oleg");

        System.out.println(clinic.next());
        System.out.println(clinic.next());
        System.out.println(clinic.next());
        System.out.println(clinic.next());
    }

    public void add(String name) {
        queue.addLast(name);
    }

    public void addUrgent(String name) {
        queue.addFirst(name);
    }

    public String next() {
        if (queue.isEmpty()) {
            return null;
        }
        String first = queue.getFirst();
        queue.removeFirst();

        return first;
    }


// 2. LinkedList: очередь в поликлинике
//
//Напишите класс tasks.collections.Clinic с LinkedList<String> внутри:
//        - void add(String name) ставит в конец очереди
//  - void addUrgent(String name) ставит в начало
//  - String next() возвращает первого и убирает его из очереди, а если она пуста, возвращает null
//
//tasks.collections.Clinic clinic = new tasks.collections.Clinic();
//  clinic.add("Аня");
//  clinic.add("Петя");
//  clinic.addUrgent("Олег");
//Четыре вызова next() вернут: Олег, Аня, Петя, null.
}
