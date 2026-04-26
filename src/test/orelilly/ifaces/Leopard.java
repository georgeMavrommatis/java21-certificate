package test.orelilly.ifaces;

import java.util.List;

interface black{
    public static List foo(){
        return List.of("black");
    }


    private void f(){
        foo();
    }
}
public class Leopard implements black{

    private Leopard(){
        pc p = new pc();
        p.tryMe();
        pc.pc2 p2 = new pc().new pc2();
    }
    public List foo(){
        pc p = new pc();
        //pc.pc2 p2 = new pc().new pc2(){

       // };
        p.doIt();
        return List.of("Leopard");


    }

    private final class pc{
        private pc(){}

        private void doIt(){

        }

        private final class pc2{
            private pc2(){
                pc p = new pc();
            }
        }

        private void tryMe(){

        }
    }

    public static void main(String... args) {
        System.out.println(black.foo());
        black l = new Leopard();
       /* System.out.println(l.test.foo());*/
    }

}

class g{

    public g(){
        //Leopard l = new Leopard();
    }
}
