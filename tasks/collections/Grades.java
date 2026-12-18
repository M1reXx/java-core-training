package tasks.collections;

import java.util.ArrayList;
import java.util.List;

public class Grades {
    static void main() {
        List<Integer> grades = new ArrayList<>(List.of(5, 2, 3, 8, 10, 1, 7));
        List<Integer> newGrades = new ArrayList<>();

        double avg = 0;

        for (int i = 0; i < grades.size(); i++) {
            if (grades.get(i) >= 4) {
                newGrades.add(grades.get(i));
            }
        }

        for (int i = 0; i < newGrades.size(); i++) {
            avg += newGrades.get(i);
        }

        System.out.println(newGrades);
        System.out.println(avg / newGrades.size());
    }
}


//1. ArrayList: чистка оценок
//
//Дан список оценок. Удалите все оценки ниже 4 и выведите список и среднее арифметическое оставшихся.
//        List<Integer> grades = new ArrayList<>(List.of(5, 2, 3, 8, 10, 1, 7));
//  [5, 8, 10, 7]
//          7.5
//Подсказка: удаление внутри for-each вызовет ConcurrentModificationException.
//        Ещё помните, что remove(int) удаляет по индексу, а не по значению.
