package test.generics;

import java.util.ArrayList;

public class ImediateMethodCast {
    public void show(){
        System.out.println("ImediateMethodCast");
    }
}

class Bi extends ImediateMethodCast{
    public void print(){
        System.out.println("Bi");
    }


}

class Ci{
    public void foo(ImediateMethodCast imediateMethodCast){
        System.out.println(imediateMethodCast instanceof Bi);
        imediateMethodCast.show();
    }

    public static void main(String[] args) {
        Ci ci = new Ci();
        ci.foo(new Bi());

        ArrayList<?> a = new ArrayList<>();

    }
}
