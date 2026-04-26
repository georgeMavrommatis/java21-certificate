package test.arrayexamples;

import java.util.Arrays;
import java.util.Comparator;

public class MyArrays {

    private int[] arrs;
    private int[] arrs2 = new int[]{1 , 4, 3, 1, 4, 5, 2, 9};
    private int[] arrs3 = {1 , 2};
    private int[][] arrs4;
    private int[][] arrs5 = new int[][]{{1 , 2},{1, 2}};
    private int[][] arrs6 = {{1 , 2},{1, 2}};


    public void copyArray(){
        int[] newArr = new int[10];
        System.arraycopy(this.arrs2, 0, newArr, 0, 1);
        System.out.println(newArr);

        newArr = Arrays.copyOf(this.arrs2, newArr.length);
        System.out.println(newArr);
        Arrays.sort(newArr);
        System.out.println(Arrays.binarySearch(newArr, 4));
        Arrays.fill(newArr, 56);
        System.out.println(Arrays.equals(this.arrs2, newArr));

        String[] names1 = new String[] {"ann" , "To" , "3"};
        String[] names2 = new String[] {"1" , "23" , "3"};
        System.out.println(Arrays.equals(names1, names2));
        Arrays.sort(names1, Comparator.comparingInt(s -> ((String) s).length()));
        System.out.println(Arrays.equals(names1, names2));
    }
}
