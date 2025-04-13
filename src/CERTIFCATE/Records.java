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
}
