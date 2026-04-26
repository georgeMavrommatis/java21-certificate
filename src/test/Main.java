package test;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class Main {
    private AtomicInteger s1 = new AtomicInteger(0); // w1
    private int s2 = 0;

    private void countSheep() throws InterruptedException {
        try (var service = Executors.newSingleThreadExecutor()) { // w2
            for (int i = 0; i < 100; i++)
                service.execute(() -> {
                    s1.getAndIncrement(); s2++; }); // w3
            Thread.sleep(6);
            System.out.println(s1 + " " + s2);
        }
    }
    public static void main(String... nap)
            throws InterruptedException {
        List<String> fruits = Arrays.asList("apple", "banana", "cherry");
        String result = fruits.stream()
                .collect(Collectors.joining(", "));
        System.out.println(result);  // Output: apple,banana,cherr
    }
}
