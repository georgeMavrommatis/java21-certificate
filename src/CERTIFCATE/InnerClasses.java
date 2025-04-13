package CERTIFCATE;

public class InnerClasses {


    public String v1;
    private String v2;

    class inner1 {

        public String v3;
        private String v4;
        private static String v5;

        private void m1() {
            //inner class can use upper class fields and methods
            m4();
            m2();
            String s = v1;
            s = v2;
        }

        public static void m4(){

        }

    }

    public void m2() {

    }

    public static void m3() {

    }

    public static void main(String[] args) {

        //but object of inner class cannot use anything from the upper class;
        InnerClasses.inner1 inner1 = new InnerClasses().new inner1();
        inner1.m1();
        String s;

        //inner1.m2();
        //inner1.m3();
        inner1.m4();
        //inner1.v1;
        //inner1.v2;
        s = inner1.v3;
        s = inner1.v4;
        s = inner1.v5;
    }
}
