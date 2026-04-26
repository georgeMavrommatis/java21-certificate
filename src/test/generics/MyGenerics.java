package test.generics;

public class MyGenerics {

    public static <T extends Distribution> void myGenericMethod(Class<T> t){
        System.out.println(t.getName());
    }
}
