package test.inheritance.example2;

import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Parent {
    int i = 0;

    public void foo() {
        System.out.println("Parent test.foo");
    }
}

abstract class Child extends Parent {
    static int i = 0;
    /*public static void test.foo(){
        System.out.println("Parent test.foo");
    }*/
}

class Child2 extends Parent {
    static int i = 0;
    /*public static void test.foo(){
        System.out.println("Parent test.foo");
    }*/
}

sealed interface f permits g, h {

}

non-sealed interface g extends f {
}

non-sealed class h implements f {

}

final record Gecko() {
}

abstract interface Herbivore {
}


interface j {
    public static void g() {

    }

    default void foo() {
    }
}

class j2 implements j {
    public void g() {

    }

    public void foo() {
        j.super.foo();
    }
}


class g2 /*implements go */ {

    interface go {
        public static int x = 0;

        public static int foo() {
            return 2;
        }

        default void f() {

        }

        class h {

        }
    }

    public static int x = 0;

    public void foo2() {

        go.foo();

    }

    class Weather {
        enum Seasons {
            WINTER, SPRING, SUMMER, FALL
        }

        public static void main(String[] args) {
            Seasons v = null;
            switch (v) {
                case SPRING -> System.out.print("s");
                case WINTER -> System.out.print("w");
                case SUMMER -> System.out.print("m");
                default -> System.out.println("missing data");
            }
        }
    }


}

class Ghost {
    public static void boo() {
        System.out.println("Not scared");
    }

    protected class Spirit {
        public void boo() {
            System.out.println("Booo!!!");
        }
    }

    public static void main(String... haunt) {
        var g = new Ghost().new Spirit() {
        };
        if (g instanceof Spirit) {
            System.out.println("Spirit");
        }
    }
}

class Ostrich {
    private int count;

    static class OstrichWrangler {
        public int stampede() {
            return 0;
        }
    }

    public static void main(String[] args) {
        OstrichWrangler wrangler = new OstrichWrangler();
        wrangler.stampede();
    }
}



abstract class Deer {
    int x;

    enum Food {APPLES, BERRIES, GRASS}
    protected class Diet extends Deer {
        int x;
        private Food getFavorite() {
            x = Deer.this.x;
            x = super.x;
            return Food.BERRIES;
        }
    }
    }


    enum P{
        OK();
        P(){

        }
    }


    abstract class b{
        abstract void foo();
    }

    interface a{
        void foo();
    }

    class v{
        public long g(){
            var n = new b(){
                @Override
                void foo() {

                }
            };

            var n2 = new a(){
                @Override
                public void foo() {

                }
            };

            a t = () -> {};
            var t2 = (a)(() -> {});

            byte bi = 0b101;
            switch (bi){
                case  0101:;
            }



           return (long)1.0;
        }


    }


    class c{
        public void method() {
            x(( x) -> {}, ( x,  y) -> false);
        }
        public void x(Consumer<String> x, BinaryOperator<Boolean> y) {}

        Predicate<String> ps = s->{
            class jhg{
                private static int x;
            }
            return true;
        };


    }


    class d{
        public static void main(String[] args) {
            Function<Integer, Integer> s = a -> {
                return a + 4 * Integer.valueOf(1);
            };
            Function<Integer, Integer> b = a ->{
                return a * 3;
            };
            Function<Integer, Integer> c = a -> {
                return a / 3;
            };
            Function<Integer, Integer> d = a -> {
                return a - 3;
            };
            Function<Integer, Integer> e = s.compose(b).compose(c).andThen(d);
            System.out.print(e.apply(10));
        }
    }


class Hyena {
    private int age = 1;
    public static void main(String[] args) {
        var p = new Hyena();
        double height = 10;
        int age = 1;
        //age = 2;
        p.testLaugh(new Hyena(),  var -> age <= 10);

    }
    void testLaugh(Hyena panda, Predicate<Hyena> joke) {
        var r = joke.test(panda) ? "hahaha" : "silence";
        System.out.print(r);
    }
}

class y {
    public static void main(String[] args) {
        List<String> s = Arrays.asList("a", "b", "j","c");
        s.sort((s1,s2)->{
            int i = s1.compareTo(s2);
            return i;
        });
        System.out.println(s);
    }
}
