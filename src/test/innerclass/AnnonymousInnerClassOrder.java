package test.innerclass;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class AnnonymousInnerClassOrder {

    public String s;
   public BigDecimal getDiscount(){
       return new BigDecimal("0.01");
   }

    public BigDecimal getValue(){
        return new BigDecimal("10.01");
    }

    public static void main(String[] args) {
       String ho = "ho";
       AnnonymousInnerClassOrder annonymousInnerClassOrder = new AnnonymousInnerClassOrder(){
            @Override
            public BigDecimal getDiscount() {
                this.s = ho;
                return new BigDecimal("10.01");
            }
        };

        AnnonymousInnerClassOrder annonymousInnerClassOrder2 = new AnnonymousInnerClassOrder();



        System.out.println(annonymousInnerClassOrder.getDiscount());
        //ho="sfsf"; // will thow exception
        System.out.println(annonymousInnerClassOrder.getValue());
        System.out.println(annonymousInnerClassOrder2.getDiscount());
        System.out.println(annonymousInnerClassOrder2.getValue());

        /*Anonymous classes typically used with Functional interfaces*/

        List<String> items = Arrays.asList("1","2","0","13","7");
        Collections.sort(items, new Comparator<String>() {

            @Override
            public int compare(String o1, String o2) {
                return o1.length() - o2.length();
            }
        });
        System.out.println(items);

        // or
        Collections.sort(items, (o1, o2) -> o2.length() - o1.length());
        System.out.println(items);

        //or
        Collections.sort(items, Comparator.comparingInt(String::length));
        System.out.println(items);

        //or
        Comparator<String> comparator = (o1, o2) -> o2.length() - o1.length();
        Collections.sort(items, comparator);
        System.out.println(items);

        //method reference
        List<String> lis = Arrays.asList("1","2","0","13","7");
        Collections.sort(lis, (s1,s2)-> s1.compareTo(s2));
        //equal to
        Collections.sort(lis, String::compareTo);
        System.out.println(items);
    }
}
