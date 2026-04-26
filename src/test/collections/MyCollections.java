package test.collections;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.SequencedCollection;
import java.util.SequencedMap;
import java.util.SequencedSet;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class MyCollections {

    class Test {
        public String name;

        public Test(String name) {
            this.name = name;
        }
    }

    public void examples(){

        /*initial capacity 16 elements and auto expands*/
        Deque<Test> stack1 = new ArrayDeque<>(1);
        Deque<Test> stack = new ArrayDeque<>();
        stack.peekFirst();
        stack.offerFirst(new Test("1"));
        stack.offerFirst(new Test("10"));
        stack.offerLast(new Test("100"));
        stack.offerLast(new Test("10066"));
        stack.offer(new Test("100"));
        System.out.println(stack);
        stack = stack.reversed();
        System.out.println(stack);
        stack.peekFirst();
        stack.peekLast();
        stack.pollFirst();
        stack.pollLast();
        stack.poll();

        //null is not allowed in the Deque Interface

        Set<String> set = new HashSet<>();
        set.add("foo");


        List<String> l = new ArrayList<>(set);
        l.sort(String::compareTo);
        Collections.sort(l);


        /*unmodifiable List*/
        List<String> s = Collections.unmodifiableList(l);
        //s.add("5"); //throws java.lang.UnsupportedOperationException
        //s.remove("5"); //throws java.lang.UnsupportedOperationException

        /*Synchronized map*/
        Map<String,String> map = Collections.synchronizedMap(Map.of("k1","v1"));
        /*Copy on write, each thread creates a copy on memory for this list, and eventually at the end
        * the outcome is merged, when threads are finished*/
        List<String> cowL = new CopyOnWriteArrayList<>(l);

    }

    public static void main(String[] args) {
        MyCollections m = new MyCollections();
        m.examples();


        class Item{
            String name;
            Double price;

            public Item(String name, Double price) {
                this.name = name;
                this.price = price;
            }

            @Override
            public String toString() {
                return this.name + " " + this.price;
            }
        }
        List<Item> myList = Arrays.asList(
                new Item("TOY", 90.0),
                new Item("TOY", 102.0),
                new Item("TOY", 107.0),
                new Item("TOY", 101.0),
                new Item("Chair", 109.0),
                new Item("Chair", 90.0)
        );

        Comparator<Item> comparatorPrice = (i1, i2) -> i1.price.compareTo(i2.price);
        Comparator<Item> comparatorName = (i1, i2) -> i1.name.compareTo(i2.name);
        Collections.sort(myList, comparatorName.thenComparing(comparatorPrice));
        System.out.println(myList);



        SequencedCollection<String> c = List.of("1","10","2");
        SequencedSet<String> s = new LinkedHashSet<>();
        s.add("1");
        s.add("10");
        s.add("1");
        SequencedMap<String,String> smt = new TreeMap<>();
        SequencedMap<String,String> smk = new LinkedHashMap<>();
        smt.put("1", "1");
        smk.put("1", "1");
    }
}
