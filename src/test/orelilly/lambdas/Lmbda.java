package test.orelilly.lambdas;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class Lmbda {
    Supplier th = ()-> {
        if(true){
            throw new RuntimeException();
        }else{
            try {
                foo();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            foo();
        }
        return 1;
    };
    private void foo() throws RuntimeException{
        String s = "l";
        //s = "k";

        Consumer<String> consumer =  (k) -> {
            System.out.println(s);
        } ;
        consumer.accept(s);
        //s="p";
        //s = s.substring(0);
        Integer i = 0;
        Integer j = --i;

        Consumer<String> ss = (var x) -> {System.out.println(x);};
        BiConsumer<String, Integer> gg = (var s2, var t) -> System.out.println("");
    }

    public static void main(String[] args) {
       try{
           new Lmbda().th.get();
       }catch (Exception e){
           e.printStackTrace();
       }
    }
}
