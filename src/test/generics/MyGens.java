package test.generics;

public class MyGens {

    //ACCEPTS ONLY FROM B and below (extensions)
    //Set<? extends B> test.foo = new HashSet<MyGens>();

    //ACCEPTS ONLY FROM B and upper (extensions)
    //Set<? super B> foo2 = new HashSet<C>();

    //if no upper/lower generic bound is set then types must much exactly and no covariant types compile
    //Set<B> foo3 = new HashSet<C>();
    //Set<B> foo4 = new HashSet<MyGens>();

    //the diamond operator is allowed only on the right side.
    //List<> list = new ArrayList<String>();
}

class B extends MyGens {

}

class C extends B {

}
