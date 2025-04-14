package CERTIFCATE.Inheritance;

public class HiddenMethodsFields {

    static class Parent{
        public static String text ="Parent";
        static void parent(){
            System.out.println("Parent method");
        }
    }

    static class Child extends Parent{
        static String text ="Child";
        static void parent(){
            System.out.println("Child method");
        }
    }

    public static void main(String[] args) {
        Parent p = new Child();
        p.parent();
        ((Child)p).parent();
        Parent.parent();
        Child.parent();

        System.out.println(p.text);
        System.out.println(((Child)p).text);
        System.out.println(Parent.text);
        System.out.println(Child.text);
    }
}
