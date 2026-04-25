package CERTIFCATE;

public class InnerClass {
    String name[] = {"A", "B"};
    static String name2 = "";
    class innerClass {
        void method(){
            for(String s : name){
                System.out.println(s);
            }
        }

        private void method2(){}
    }
    public static  void m3(){

    }


}
class C{
    public static void main(String[] args) {
        InnerClass.innerClass innerClass = new InnerClass().new innerClass();
        innerClass.method();
        //innerClass.method2(); //outside class not work
    }
}
