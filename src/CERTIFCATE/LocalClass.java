package CERTIFCATE;

public class LocalClass {

    String[] arr = {"A", "B", "C", "D", "E", "F", "G", "H"};
    static String[] arr2 = {"A", "B", "C", "D", "E", "F", "G", "H"};
    public void method(){

        /*static todo cannot be static or have any access modifier*/ class localClass{
            static String f;
            static final String f2;
            String f3;
            {
                f = "f";
            }

            static {
                f2 = "f";
            }

           protected localClass(){}
           private localClass(String f){}

            static void foo(){

            }

            interface f{

            }

            enum Weather{
                Sunny
            }

            void iterating(){
                for(String s : arr){

                }
                arr[1] = "B";

                for(String s : arr2){

                }
                arr[1] = "B";
            }
        }

        arr[2] = "B";

    }

    class innerClass{
        public void method(){

            /*static todo cannot be static*/ class localClass{
                static String f;
                static final String f2;
                String f3;
                {
                    f = "f";
                }

                static {
                    f2 = "f";
                }

                protected localClass(){}
                private localClass(String f){}

                void iterating(){
                    for(String s : arr){

                    }
                    arr[1] = "B";

                    for(String s : arr2){

                    }
                    arr[1] = "B";
                }
            }

            arr[2] = "B";

        }
    }

    public static void main(String[] args) {
        LocalClass l  = new LocalClass();
        l.method();
    }
}
