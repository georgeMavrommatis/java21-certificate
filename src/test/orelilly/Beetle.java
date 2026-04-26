package test.orelilly;

import java.util.function.Predicate;

abstract interface HasExoskeleton {
    double size = 2.0f;
    abstract int getNumberOfSections();
    default double getSize() {
        return size;
    }

    static double getSize2() {


        return size;
    }
}

abstract class Insect implements HasExoskeleton {
    static int i =0 ;
    abstract int getNumberOfLegs();
}

public class Beetle extends Insect {
    int x = 0;

    class b {
        int x = 0;

        public void gt(){
            int i = this.x;
            i=Beetle.this.x;
        }
    }
    int getNumberOfLegs() { return 6; }
    int getNumberOfSections(int count) { return 1; }

    @Override
    public int getNumberOfSections() {
        return 0;
    }
}

enum obo{
    bo,no;
     obo(){

    }
}

interface ηγ{
    public abstract void ooppp();
}

abstract  class jg{
   // private abstract void ooppp();
}

class bp{

}

class bp2 extends  bp{

}

class oi{
    public static void main(String[] args) {
        bp p = (bp2)new bp();
    }
    Predicate p;
}

sealed class fg extends oi permits ss {

}

non-sealed class ss  extends fg{

}

