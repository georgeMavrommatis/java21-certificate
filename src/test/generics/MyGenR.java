package test.generics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record MyGenR<To/* extends String*/>(/*To to*/) {

    MyGenR(To to) {
        this();
        System.out.println(to.getClass().getName());
    }
}

record MySimple() {

}

class Tr {


}

class Tg<T extends Tr>/*extends Tr*/ {

    Tg(T t) {
        System.out.println("\t----> " + t.getClass().getName());
    }
}

class test {
    public static void main(String[] args) {
        MyGenR b = new MyGenR(new Tr());
        MyGenR<Tr> b2 = new MyGenR(new Tr());
        MyGenR b3 = new MyGenR<Tr>(new Tr());
        MyGenR<Exception> b4 = new MyGenR(new Tg(new Tr()));
        MySimple s = new MySimple();
    }


     /*<T2 super test> T2 ho(T2 t){

    }*/
}


class p {
    public List<CharSequence> hairy(List<String> list) {
        return null;
    }

    public Map<CharSequence, CharSequence> hairy(Map<CharSequence, CharSequence> map) {
        return null;
    }
}

class p1 extends p {
    //@Override
    //public ArrayList<String> hairy(List<String> list) { return null; }

    public Map<Object, Object> hairy(HashMap<Object, Object> map) {
        return null;
    }

    public  <U extends Exception, K>
    void printException(U u , String s) {
        List<?> list = new ArrayList<>();
        System.out.println(u.getMessage());
    }

    public static void main(String[] args) {
        p1 p = new p1();
        p.<Exception, String>printException(new NullPointerException ("D"), "");
    }
}
