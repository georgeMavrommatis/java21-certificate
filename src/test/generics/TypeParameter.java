package test.generics;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

class T{

}

public class TypeParameter <T>{
    T t;
    TypeParameter(T t){
        this.t = t;
        var q = List.of();
        //q.add(1);
        List<?> q2 = new LinkedList<>();
        List q3 = new LinkedList<>();
        //q.add("r");
        Iterator i = q2.iterator();
        //String s1 = (String) i.next();
        do{

        }while(i.hasNext());
    }

    T booo(){
            return t;
    }
}

class Ct{


    Ct(){
        TypeParameter t = new <Exception>TypeParameter<String>(new String());
        t.booo();


    }
}

class V21{
    public static void main(String[] args){
        Ct t = new <Exception>Ct();

        var map = new HashMap<Integer, Integer>();
        map.put(1, 10);
        map.put(2, 20);
        map.put(3, null);
        map.merge(1, 7, (a,b) -> a - b);
        map.merge(3, 4, (a,b) -> a - b);
        System.out.println(map);


    }


}
