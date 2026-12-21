package tasks.streams;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {
    static void main() {
        List<Person> people = List.of(
                new Person("Анна", 25, "Киев"),
                new Person("Иван", 31, "Львов"),
                new Person("Мария", 25, "Киев"),
                new Person("Пётр", 40, "Одесса"),
                new Person("Ольга", 31, "Киев"));

        List<String> strings = List.of("1", "8", "7", "55", "8", "82", "77", "658", "8");

        List<String> flatMapList = List.of("java stream api", "lambda expression");

        header(1);
        task1(strings);
        System.out.println();

        header(2);
        task2();
        System.out.println();

        header(3);
        task3();
        System.out.println();

        header(4);
        task4(people);
        System.out.println();

        header(5);
        task5(people);
        System.out.println();

        header(6);
        task6(people);
        System.out.println();

        header(7);
        task7(people);
        System.out.println();

        header(8);
        task8(people);
        System.out.println();

        header(9);
        task9(people);
        System.out.println();

        header(10);
        task10(flatMapList);
        System.out.println();
    }

    //1 Перемножь все числа из списка строк, которые меньше 10 (reduce). Используй список из предыдущего задания.
    public static void task1(List<String> list) {
        Integer reduce = list.stream()
                .map(Integer::valueOf)
                .filter(i -> i < 10)
                .reduce(1, (a, b) -> a * b);

        System.out.println(reduce);
    }

    //2 Используя IntStream.rangeClosed(1, 10), возьми чётные числа, возведи их в квадрат и посчитай сумму.
    public static void task2() {
        int sum = IntStream.rangeClosed(1, 10)
                .filter(i -> i % 2 == 0)
                .map(n -> n * n)
                .sum();

        System.out.println(sum);
    }

    //3 Создай бесконечный стрим Stream.iterate(1, n -> n * 2) и выведи первые 8 элементов (limit).
    public static void task3() {
        List<Integer> list = Stream.iterate(1, n -> n * 2)
                .limit(8)
                .toList();

        System.out.println(list);
    }

    //4 Получи имена людей старше 30 лет, отсортированные по алфавиту.
    public static void task4(List<Person> list) {
        List<String> people = list.stream()
                .filter(p -> p.getAge() > 30)
                .sorted(Comparator.comparing(Person::getName))
                .map(Person::getName)
                .toList();

        System.out.println(people);
    }

    //5 Посчитай, сколько людей живёт в каждом городе (Collectors.groupingBy с counting()).
    public static void task5(List<Person> list) {
        Map<String, Long> collect = list.stream()
                .collect(Collectors.groupingBy(Person::getCity, Collectors.counting()));

        System.out.println(collect);
    }

    //6 Найди средний возраст всех людей (mapToInt(...).average()).
    public static void task6(List<Person> list) {
        double average = list.stream()
                .mapToInt(Person::getAge)
                .average()
                .orElse(0);

        System.out.println(average);
    }

    //7 Найди самого старшего человека (max(Comparator.comparingInt(...))).
    public static void task7(List<Person> list) {
        List<Person> max = list.stream()
                .max(Comparator.comparingInt(Person::getAge))
                .stream().toList();

        max.stream()
                .map(Person::getName)
                .forEach(p -> System.out.println("Person с именем " + p));
    }

    //8 Собери Map<String, Integer>, где ключ — имя, значение — возраст (Collectors.toMap).
    public static void task8(List<Person> list) {
        Map<String, Integer> collect = list.stream()
                .collect(Collectors.toMap(Person::getName, Person::getAge, (a, b) -> a));

        System.out.println(collect);
    }

    //9 Выведи людей из Киева, отсортированных сначала по возрасту, а при равном возрасте по имени (thenComparing).
    public static void task9(List<Person> list) {
        List<String> people = list.stream()
                .filter(p -> p.getCity().equals("Киев"))
                .sorted(Comparator.comparingInt(Person::getAge).thenComparing(Person::getName))
                .map(Person::getName)
                .toList();

        System.out.println(people);
    }

    //10 Есть список предложений List.of("java stream api", "lambda expression").
    //Получи все слова в один список (flatMap + Arrays.stream).
    public static void task10(List<String> list) {
        List<String> words = list.stream()
                .flatMap(w -> Arrays.stream(w.split(" ")))
                .toList();

        System.out.println(words);
    }

    public static void header(int number) {
        System.out.println("============================TASK " + number + "============================");
    }
}


//Ответы для проверки

//1   3584
//2   220
//3   [1, 2, 4, 8, 16, 32, 64, 128]
//4   [Иван, Ольга, Пётр]
//5   {Киев=3, Львов=1, Одесса=1} (порядок ключей может отличаться)
//6   30.4
//7   Person с именем Пётр
//8   {Анна=25, Иван=31, Мария=25, Пётр=40, Ольга=31} (порядок может отличаться)
//9   [Анна, Мария, Ольга]
//10  [java, stream, api, lambda, expression]