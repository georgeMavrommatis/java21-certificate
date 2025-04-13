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

    public void overloadThis(Float a, Float b){
        System.out.println("2");
    }

    public void overloadThis(Object... a){
        System.out.println("3");
    }

    public void overloadThis(Long... a){
        System.out.println("4");
    }



    public static void main(String[] args) {
        MethodOverload methodOverload = new MethodOverload();
        System.out.println("(1, 1) : ");
        methodOverload.overloadThis(1, 1);
        System.out.println("(1, 1.0f)");
        methodOverload.overloadThis(1, 1.0f);
        System.out.println("(1.0f, 1.0f)");
        methodOverload.overloadThis(1.0f, 1.0f);
        System.out.println("(1.0f, 1.0)");
        methodOverload.overloadThis(1.0f, 1.0);
        System.out.println("(Integer.valueOf(1), Integer.valueOf(1))");
        methodOverload.overloadThis(Integer.valueOf(1), Integer.valueOf(1));
        System.out.println("(Integer.valueOf(1))");
        methodOverload.overloadThis(Integer.valueOf(1));
        System.out.println("(Long.valueOf(1), Long.valueOf(1))");
        methodOverload.overloadThis(Long.valueOf(1), Long.valueOf(1));
        System.out.println("(1)");
        methodOverload.overloadThis(1);

    }
}
