package tasks.collections;

import java.util.HashMap;
import java.util.Map;

public class WordCounter {
    static void main() {
        String text = "кот пёс кот рыба пёс кот";

        Map<String, Integer> map = new HashMap<>();

        String[] words = text.split(" ");

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        String mostCommonWord = null;
        int max = 0;

        //...

        System.out.println(map);
        System.out.println("Most common word: " + "\"" + mostCommonWord + "\"");
    }
}


//5. HashMap: подсчёт слов
//
//Посчитайте, сколько раз встречается каждое слово, и выведите самое частое.
//String text = "кот пёс кот рыба пёс кот";
//кот: 3
//пёс: 2
//рыба: 1
//Самое частое: кот
//Порядок первых трёх строк может быть любым.
//Подсказка: пригодятся split(" "), getOrDefault и entrySet().
