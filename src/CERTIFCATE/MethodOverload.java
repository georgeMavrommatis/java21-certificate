package CERTIFCATE;

public class MethodOverload {



    //todo if uncommended then this would be ambigous with overloadThis(Object... a) at compile-time
    /*public void overloadThis(int a, Integer... b){
        System.out.println("1");
    }*/

    //todo if uncommended then this would be ambigous with overloadThis(Object... a) at compile-time
    /*public void overloadThis(int... a){
        System.out.println("2");
    }*/

    public void overloadThis(int a, int b){
        System.out.println("1");
    }
    public void overloadThis(Integer a, Integer b){
        System.out.println("1B");
    }

    public void overloadThis(Float a, Float b){
        System.out.println("2");
    }

    public void overloadThis(Double... a){
        System.out.println("3");
    }

    public void overloadThis(Long a){
        System.out.println("4");
    }

    public void overloadThis(float... a){
        System.out.println("5");
    }




}

class TestBoxing{
    public void overloadThis(Long a){
        System.out.println("1");
    }

    public void overloadThis(Long... a){
        System.out.println("1");
    }
}

class TestUnboxing{
    public void overloadThis(long a){
        System.out.println("1");
    }

    public void overloadThis(long... a){
        System.out.println("1");
    }
}

class main{
    public static void main(String[] args) {
        System.out.println("overallTests\n");
        overallTests();
        System.out.println("\nboxingAndWidening\n");
        boxingAndWidening();
        System.out.println("\nunboxingAndWidening\n");
        unboxingAndWidening();
    }

    private static void boxingAndWidening() {
        TestBoxing testBoxing = new TestBoxing();
        //not work
        //testBoxing.overloadThis(1);
        //testBoxing.overloadThis(1, 1);
    }
    private static void unboxingAndWidening() {
        TestUnboxing testUnboxing = new TestUnboxing();
        //work
        testUnboxing.overloadThis(1);
        testUnboxing.overloadThis(1, 1);
        testUnboxing.overloadThis(1l);
        testUnboxing.overloadThis(1l, 1l);
        testUnboxing.overloadThis(Integer.valueOf(1));
        testUnboxing.overloadThis(Integer.valueOf(1), Integer.valueOf(1));
        //Not work
        //testUnboxing.overloadThis(Double.valueOf(1), Double.valueOf(1));

    }

    private static void overallTests() {
        MethodOverload methodOverload = new MethodOverload();
        System.out.println("(1, 1) : ");
        methodOverload.overloadThis(1, 1);
        System.out.println("(1, 1.0f)");
        methodOverload.overloadThis(1, 1.0f);
        System.out.println("(1.0f, 1.0f)");
        methodOverload.overloadThis(1.0f, 1.0f);
        System.out.println("(1.0f, 1.0)");
        methodOverload.overloadThis(1.0f, 1.0f);
        System.out.println("(Integer.valueOf(1), Integer.valueOf(1))");
        methodOverload.overloadThis(Integer.valueOf(1), Integer.valueOf(1));
        System.out.println("(Integer.valueOf(1))");
        methodOverload.overloadThis(Integer.valueOf(1));
        System.out.println("(Long.valueOf(1), Long.valueOf(1))");
        methodOverload.overloadThis(Long.valueOf(1), Long.valueOf(1));
        System.out.println("(1)");
        methodOverload.overloadThis(1);
        System.out.println("(Float.valueOf(1), Float.valueOf(1))");
        methodOverload.overloadThis(Float.valueOf(1), 1);
    }
}
