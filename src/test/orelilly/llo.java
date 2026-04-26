package test.orelilly;

public class llo {

    enum FOOD {
        BERRIES, INSECTS {
            public boolean isHealthy() { return true; }},
        FISH, ROOTS, COOKIES, HONEY;
        //public abstract boolean isHealthy();
    }

    foo l = new foo();
    private String s = "f";
    public static void hello(){
        System.out.println("hello");
    }

    public void b(){
        System.out.println("b");
    }

    interface iface{
        public static void hello2(){
            System.out.println("hello");
        }
    }

    abstract class asb{
        public static void hello2(){
            System.out.println("hello");
        }
    }

    static class foo extends abs implements iface{
       // @Override
        public void b(){
            System.out.println("b");
            b();
        }

        public static void hello(){
            System.out.println("hello");
        }

        @Override
        protected void foo2() {

        }
    }

    public static void main(String[] args) {
        lof.lo l = new lof().new lo();
        //l.fyi();

    }
}
