package CERTIFCATE;

public class StringBlocks {

    public static void main(String[] args) {
        String s1 = "Hello World";
        String s2 = """
                        Hello World""";
        String s3 = """
                        Hello World
                        """;

        System.out.println("s1.equals(s2): " + s1.equals(s2));
        System.out.println("s1.equals(s3): " + s1.equals(s3));
        System.out.println("s2.equals(s3): " + s2.equals(s3));
        System.out.println("s2.intern().equals(s3.intern()): " + s2.intern().equals(s3));
        System.out.println(s1+"|");
        System.out.println(s2+"|");
        System.out.println(s3+"|");
    }
}
