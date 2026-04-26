package test.generics.common.ifaces;

import java.util.Arrays;


public class MyCloanableExample{

    public static void example() throws CloneNotSupportedException {
        MyCloanable m = new MyCloanable("foo", Arrays.asList("bar", "baz"), Arrays.asList("bar", "baz"));
        MyCloanable m2 = (MyCloanable)m.clone();

        /*Shallow copy*/
        System.out.println("Shallow copy");
        System.out.println(m == m2);
        System.out.println(m.equals(m2));
        System.out.println(m.strings == m2.strings);
        System.out.println(m.strings.equals(m2.strings));
    }
}
