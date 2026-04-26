package test.orelilly.lambdas;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.function.Predicate;
public class Hyena {

    private int age = 1;
    public static void main(String[] args) {

        boolean[] h = new boolean[10];
        int y = h.length;
        String s = "";
        s.length();
        List<?> e = List.of(1);
        e.size();
        var date = LocalDate.of(2022, Month.MARCH, 13);
        var time = LocalTime.of(1, 30);
        var zone = ZoneId.of("US/Eastern");
        var dateTime1 = ZonedDateTime.of(date, time, zone);
        var dateTime2 = dateTime1.plus(1, ChronoUnit.HOURS);

        long diff = ChronoUnit.HOURS.between(dateTime1, dateTime2);
        int hour = dateTime2.getHour();
        boolean offset = dateTime1.getOffset()
                == dateTime2.getOffset();
        System.out.println("diff = " + diff);
        System.out.println("hour = " + hour);
        System.out.println("offset = " + offset);

        /*int i = 10, j=0;
        System.out.print(i=(short)10);

        if(2.0f == Integer.valueOf(1)){

        }

        int[] a = new int[10];
        for(var t : a){

        }

        int i2=0;
        final int i3=0;
        switch (i2){
            case i3:
        }*/
        /*Long.reverse(2);
        System.out.print("""
          \"# forks = " + numForks +
           " # knives = " + numKnives +
          # cups = 0"""+3);

        Set<?> set = Set.of("lion", "tiger", "bear");
        var s = Set.copyOf(set);
        Consumer<Object> consumer = System.out::println;
        s.forEach(consumer);*/

       /* int i = 9;
        Byte b = 0;
        var p = new Hyena();
        double height = 10;
        int age = 1;
        testLaugh(p, p2 -> p2.age<10);
        age = 2;*/
    }
    static void testLaugh(Hyena panda, Predicate<Hyena> joke) {
        var r = joke.test(panda) ? "hahaha" : "silence";
        System.out.print(r);
    }

    public void remove(List<Character> chars) {
        char end = 'z';

        end = 'z';

        /*Predicate<Character> predicate =  c -> {
            char start = 'a'; return start <= c && c <= end && chars !=null; };*/


        char c1 = 'a';
        char c2 = 'a';
        Integer c3 = c1+c2;
    }
}
