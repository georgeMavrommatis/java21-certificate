package test.orelilly;

public class Parent {

    int i =0;

    public Parent() {

    }

    public Parent(int i) {
        this();
        this.i = i;
    }

    public Number go(){

        System.out.println("Parent go");
        return 0;
    }
}
