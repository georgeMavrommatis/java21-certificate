package test.orelilly;

public class ttt {

   /* private void test.foo(Number a){
        System.out.println("Number");
    }*/

    /*private void test.foo(Integer a){
        System.out.println("Integer");
    }*/

    private void foo(Number... a){
        System.out.println("Integer...");
    }

    /*private void test.foo(int a){
        System.out.println("int");
    }*/

    /*private void test.foo(int... a){
        System.out.println("int...");
    }*/

    public static void main(String[] args) {
        long l = 4;
        int a = 4;
        ttt ttt = new ttt();
        //ttt.foo2(a);
        ttt.foo(a);
        ttt.juggle(true, true);
        ttt.juggle(true, new boolean[]{true , false});
        //ttt.juggle(true, (boolean[])List.of(false).toArray());
        ttt.juggle(true, true, true);
    }

    public int juggle(boolean b, boolean... b2) {
        return b2.length;
    }
}
