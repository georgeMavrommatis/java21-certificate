package test.innerclass;

import java.util.HashSet;
import java.util.Set;

public class MemberInnerClassOrder {

   private Set<Item> items = new HashSet<>();
   private String rootString;



    /*static maes the context static*/
    class Item{
       private String itemName;

        public Item(String itemName) {
            this.itemName = itemName;
        }
    }
}
