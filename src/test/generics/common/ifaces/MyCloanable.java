package test.generics.common.ifaces;

import java.util.Collections;
import java.util.List;

/*Creating replica of the object in heap be implementing Cloneable to permit overriding clone methods.
*
* It uses shallow copies by default, for any mutable object if we need deep copy we need to do it manually.
* */
public class MyCloanable implements Cloneable {

    public String name;
    public List<String> strings;
    private final List<String> immutableList;

    public MyCloanable(String foo, List<String> strings, List<String> immutableList) {
        this.name = foo;
        this.strings = strings;
        this.immutableList = Collections.unmodifiableList(immutableList);
    }

    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    /*return deep copy of mutlbe list, in case the list items are also mutable, then we need to
    * customize the deep copy for them also.*/
    public List<String> getImmutableList() {
        return Collections.unmodifiableList(immutableList);
    }
}
