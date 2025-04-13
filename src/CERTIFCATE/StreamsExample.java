package CERTIFCATE;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.summarizingDouble;

public class StreamsExample {
    public static void main(String[] args) {
        parallelWithSorting();

        unorderedParallel();

        parallelWithNoSorting();

        groupingByIdentity();

        summarizingDoubleExample();
    }

    private static void summarizingDoubleExample() {
        System.out.println("\nsummarizingDoubleExample");
        List<Map.Entry<String, Double>> entries = List.of(
                Map.entry("food", 12.5),
                Map.entry("food", 8.0),
                Map.entry("travel", 50.0),
                Map.entry("travel", 20.0),
                Map.entry("books", 15.0)
        );

        // Group by key and summarize values
        Map<String, DoubleSummaryStatistics> result = entries.stream()
                .collect(groupingBy(
                        Map.Entry::getKey,
                        summarizingDouble(Map.Entry::getValue)
                ));

        // Print each group’s stats
        result.forEach((key, stats) -> {
            System.out.println("Category: " + key);
            System.out.println("  Count: " + stats.getCount());
            System.out.println("  Sum: " + stats.getSum());
            System.out.println("  Average: " + stats.getAverage());
            System.out.println("  Min: " + stats.getMin());
            System.out.println("  Max: " + stats.getMax());
        });
    }

    private static void groupingByIdentity() {
        System.out.println("\ngroupingByIdentity");
        List<String> words = List.of("apple", "banana", "apple", "orange", "banana", "apple");

        Map<String, Long> frequencyMap = words.stream()
                .collect(groupingBy(
                        Function.identity(), // Group by the word itself
                        Collectors.counting() // Count how many times each appears
                ));

        System.out.println(frequencyMap);
    }

    private static void parallelWithNoSorting() {
        System.out.println("\nparallelWithNoSorting");
        List<String> items = List.of("zebra", "apple", "mango", "banana");

        items.parallelStream()
                .map(String::toUpperCase)
                .forEach(System.out::println); // 🌀 Order varies
    }

    /**
     *  Unordered Output with forEach
     */
    private static void unorderedParallel() {
        System.out.println("\nunorderedParallel");
        List<Integer> numbers = List.of(5, 1, 3, 9, 7, 2);

        numbers.parallelStream()
                .sorted()
                .forEach(System.out::println); // ⚠️ Order NOT guaranteed
    }

    /**
     * Parallel Stream -> Order varies
     */
    private static void parallelWithSorting() {
        System.out.println("\nparallelWithSorting");
        List<Integer> numbers = List.of(5, 1, 3, 9, 7, 2);

        numbers.parallelStream()
                .sorted() //-> if not sorted then the order is preserved on they way the elements are initially placed.
                .forEachOrdered(System.out::println); // ✅ Order preserved after sorting
    }



}
