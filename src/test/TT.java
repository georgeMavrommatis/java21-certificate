package test;

public class TT {

    String s = "";

    public static void main(String[] args) {
        Mapping m = new Mapping("from", "");
        System.out.println(m);
    }
}


record Mapping(String from, String to) {
    private static String foo;

    Mapping {
        from = from.toUpperCase();
        System.out.println(
                "test.Mapping from='" + this.from() + "', to='" + this.to() + "'"
        );
    }
}