package tasks.generics;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        Box<String> box = new Box<>();

        System.out.println(box.isEmpty());

        box.put("Книга");
        System.out.println(box.get());

        NumberBox<Integer> numberBox = new NumberBox<>();
        numberBox.put(21);
        System.out.println(numberBox.doubled());

        System.out.println(max(5, 9));
        System.out.println(max("яблоко", "груша"));

        List<Integer> ints = new ArrayList<>(List.of(1, 2, 3));
        List<Number> numbers = new ArrayList<>(List.of(0.5));

        moveAll(ints, numbers);

        System.out.println(numbers);
        System.out.println(ints);
    }

    static <T extends Comparable<T>> T max(T a, T b) {
        if (a.compareTo(b) > 0) {
            return a;
        } else {
            return b;
        }
    }

    static <T> void moveAll(List<? extends T> from, List<? super T> to) {
        to.addAll(from);
        from.clear();
    }
}


//        3. Generic-метод max
//
//Возвращает больший из двух элементов любого сравнимого типа. Ограничение для T придумайте сами:
//static <T ???> T max(T a, T b)


//  4. Метод moveAll
//
//Перекладывает все элементы из одного списка в другой, после чего from остаётся пустым. Замените ??? на wildcards:
//static <T> void moveAll(List<???> from, List<???> to)
//
//Проверка:
//Box<String> box = new Box<>();
//  System.out.println(box.isEmpty());
//        box.put("Книга");
//  System.out.println(box.get());
//
//NumberBox<Integer> numberBox = new NumberBox<>();
//  numberBox.put(21);
//  System.out.println(numberBox.doubled());
//
//        System.out.println(max(5, 9));
//        System.out.println(max("яблоко", "груша"));
//
//List<Integer> ints = new ArrayList<>(List.of(1, 2, 3));
//List<Number> numbers = new ArrayList<>(List.of(0.5));
//moveAll(ints, numbers);
//  System.out.println(numbers);
//  System.out.println(ints);


//Ожидаемый вывод:
//        true
//Книга
//  42.0
//          9
//яблоко
//  [0.5, 1, 2, 3]
//          []


//Подсказки:
//        - В doubled() пригодится метод, который есть у любого Number.
//        - Для max вспомните интерфейс с методом compareTo.
//  - В moveAll один список отдаёт элементы, а другой принимает. Это как раз PECS.
//
//Вопрос на понимание: почему NumberBox<String> не скомпилируется, а Box<String> скомпилируется?
//
//Пункты 1–3 займут минут 10, а четвёртый чуть сложнее. Когда закончите, напишите, и я проверю решение.