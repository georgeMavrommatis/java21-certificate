package test.orelilly.myinh;

public class C3 extends t1{
    {
        System.out.println("C3");
    }

    public static void main(String[] args){
        t2 t = (t2)new C3();
    }

}

class t1 extends t2{
    static {
        System.out.println(" static t1");
    }
    {
        System.out.println("t1");
    }

    public t1() {
        this("_t1_s");
        System.out.println("_t1_");
    }

    public t1(String s) {

        System.out.println(s);
    }
}

class t2{
    static {
        System.out.println(" static t2");
    }
    {
        System.out.println("t2");
    }

    public t2() {
        this("_t2_s");
        System.out.println("_t2_");
    }

    public t2(String s) {
        System.out.println(s);
    }
}