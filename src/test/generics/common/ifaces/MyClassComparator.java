package test.generics.common.ifaces;

import test.generics.Product;

import java.util.Comparator;

public class MyClassComparator implements Comparator<Product> {

    /*For comparing one object with another*/
    @Override
    public int compare(Product o1, Product o2) {
        return 0;
    }

    /**
     *Example usage:
     * Product[] products = {new Product(), new Product() ...}
     * Arrays.sort(products, new MyClassComparator());
     *
     * Can create as many comparators we need for a class, and define different comparison algorithms.
     */

}
