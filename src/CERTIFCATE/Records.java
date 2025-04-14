package CERTIFCATE;

public class Records {

    record r(String s){
        //private String s2="";  //Not allowed instance fields in records
        static Integer count; //static fields allowed

        r{//compact constructor

        }

        r(){//custom constructor, must always call compact one.
            this("");
        }
    }

    record test(int count, String title){
        private static int MAX;

        /*test{
            System.out.println(count);

        }*/
        /*test(String title){
            //this(0, title);
            this.title = title;
            this.count = 0;
        }*/

        /*test(int count, String title){
            //this(0, title);
            this.title = title;
            this.count = count;
        }*/
    }

    public static void main(String[] args) {
        test t = new test(0, "foo");
    }
}
