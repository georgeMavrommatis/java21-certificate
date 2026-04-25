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

    record testNoConstructorNeeded(String s, Integer count){

    }

    record testOptionalCompactConstructor(String s, Integer count){
        testOptionalCompactConstructor{
            //this.count = 0;//this fails because in compact is already done automatically at this point
        }
    }

    record testOptionalCanonicalConstructor(String s, Integer count){
        testOptionalCanonicalConstructor(String s, Integer count){
            this.count = count;//if missing then it fails.
            this.s = s;//if missing then it fails.
        }
    }

    record testOptionalCanonicalConstructorRuntime(String s, Integer count){
        testOptionalCanonicalConstructorRuntime(String s, Integer count){
            this.count = count;//if missing then it fails.
            if(s.length()<2){
               throw new RuntimeException("s too small"); //todo it will not fail compile because an exception is thrown
            }else{
                this.s = s;
            }
        }
    }

    record testOptionalCanonicalConstructorInstanceinit(String s, Integer count){
         /*{//todo Not alloed
            this.s = "";
        }*/
        testOptionalCanonicalConstructorInstanceinit(String s, Integer count){
            this.count = count;//if missing then it fails.
            this.s = "count";//if missing then it fails.

        }
    }

    public static void main(String[] args) {
        testNoConstructorNeeded r1 = new testNoConstructorNeeded("foo", 1);
        testOptionalCompactConstructor r2 = new testOptionalCompactConstructor("foo", 2);
        testOptionalCanonicalConstructor r3 = new testOptionalCanonicalConstructor("foo", 3);
        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);

        try{
            testOptionalCanonicalConstructorRuntime r5 = new testOptionalCanonicalConstructorRuntime("f", 5);
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
