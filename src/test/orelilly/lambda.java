package test.orelilly;

import java.util.function.Function;
import java.util.function.Supplier;

interface MyL{
    boolean test(int a, int b);
    boolean equals(Object obj) ;
}
public class lambda {

    public static void main(String[] args) {
        /*1st way*/
        MyL myL = (a,b) -> a>b;

        /*2nd way*/
        g((a,b)->a>b);

        Function<Integer, Integer> f = x -> x*x;
        Supplier s = () -> 1;
        s.get();
        char end = 'z';
       /* Predicate<Character> predicate = c -> {
            char start = 'a'; return start <= c && c <= end =; };*/
       

    }

    public static void g(MyL myL){
        System.out.println(myL.test(3,4));
    }

    public static void g2(MyL myL){
        System.out.println(myL.test(3,4));
    }
}
