package test.orelilly;

public class Mammal {
    private void eat() {}
    protected static void drink() {}
    public Integer dance(String p) {
        return null; }

    public CharSequence test(Number i){
        return "";
    }

    public static void main(String[] args) {
        Mammal m = new Monkey();
        m.test(1);
    }
}
class Primate extends Mammal {
    public void eat(String p) {}
}
class Monkey extends Primate {
    public Monkey() {
    }

    public static void drink() throws RuntimeException {
    }

    public Integer dance(CharSequence p) {
        return null;
    }


    public CharSequence test(Number i) throws RuntimeException {
        return "";
    }
}
