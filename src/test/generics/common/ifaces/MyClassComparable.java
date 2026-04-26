package test.generics.common.ifaces;

public class MyClassComparable implements Comparable<MyClassComparable> {

    /*For comparing this object with another object*/
    @Override
    public int compareTo(MyClassComparable o) {
        return 0;
    }

    /**
     * Example would be having many MyClassComparable objects in an array and sorting them.
     *
     * Can only have oe sorting algorithm
     */
}
