package CERTIFCATE;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsExamples {
    public static void main(String[] args) {

        streams();
        listToStream();

        List<String> l1 = new ArrayList<>(Arrays.asList("a", "b", "c"));
        l1.remove("b");
        l1.add(1,"v");
        System.out.println(l1);
        l1.stream().map(x->x.equals("v")?"g":x).forEach(System.out::print);
    }

    private static void listToStream() {
        System.out.println("\nlistToStream");
        List<String> l1 = List.of("A", "B", "C");
        List<String> l2 = List.of("B", "C", "D");
        //TODO No flatmap needed
        List<String> response = Stream.concat(l1.stream(), l2.stream()).collect(Collectors.toList());
        System.out.println(response);
    }

    private static void streams() {
        System.out.println("\nstreams");
        Stream<String> l1 = Stream.of("A", "B", "C");
        Stream<String> l2 = Stream.of( "B", "C", "D");
        //TODO flatmap needed
        Stream<String> s = Stream.concat(l1, l2);
        List<String> response = s.distinct().sorted((s1,s2)->s2.compareTo(s1)).collect(Collectors.toList());
        System.out.println(response);
    }
}
