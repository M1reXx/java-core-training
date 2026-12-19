package tasks.collections;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;

public class UniqueWords {
    static void main() {
        List<String> football = List.of("Аня", "Петя", "Олег", "Петя");
        List<String> chess = List.of("Олег", "Ира", "Аня");

        LinkedHashSet<String> set = new LinkedHashSet<>();

        for (int i = 0; i < football.size(); i++) {
            for (int j = 0; j < chess.size(); j++) {
                if (Objects.equals(football.get(i), chess.get(j))) {
                    set.add(football.get(i));
                }
            }
        }

        System.out.println(set);

        set.clear();

        set.addAll(football);
        set.addAll(chess);

        System.out.println(set);
    }
}


//  3. UniqueWords: общие и уникальные
//
//Даны два списка. Выведите имена, которые есть в обоих, а затем все имена без повторов.
//List<String> football = List.of("Аня", "Петя", "Олег", "Петя");
//List<String> chess = List.of("Олег", "Ира", "Аня");
//  [Аня, Олег]
//        [Аня, Петя, Олег, Ира]
//Подсказка: порядок вывода сохранит LinkedHashSet, а HashSet его не гарантирует.
