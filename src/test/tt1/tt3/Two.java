package test.tt1.tt3;

public class Two {

     String foo ="";
     public static void main(String[] args) {
          StringBuilder text = new StringBuilder();
          text.append("42");
          text.delete(1,30000);
          System.out.println(Math.random());



     }

     static class Foo{
          static int y;
     }

     class Bar{
          int x;
     }
}

 class Access {
     final String str1 = "Access.str1";

     public static void main(final String args[]) {
          final String str1 = "LocalVar.str1";

          class Helper { String getStr1() { return str1; } }
          class Inner {
               String str1 = "Inner.str1";
               Inner() {
                    System.out.println( );
               }
          }
          Inner inner = new Inner();
     }
}
