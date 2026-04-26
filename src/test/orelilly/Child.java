package test.orelilly;

public class Child extends Parent {

    @Override
    public Double go(){
        var s = new abs(){

            @Override
            protected void foo2() {

            }
        };
        System.out.println("Parent go");
        int i=0;
        double d = 1;
        return d;
    }
}
