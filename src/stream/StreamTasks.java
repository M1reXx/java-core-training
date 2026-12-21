package stream;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamTasks {
    static void main() {
        ArrayList<String> strings = new ArrayList<>(List.of("1", "8", "7", "55", "8", "82", "77", "658", "8"));

        Map<Boolean, List<Integer>> collect = strings.stream()
                .map(Integer::valueOf)
                .collect(Collectors.partitioningBy(i -> i % 2 == 0));

        System.out.println(collect);

    }
}
