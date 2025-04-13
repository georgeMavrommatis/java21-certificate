package CERTIFCATE;

public class SwitchCases {

    sealed interface Shape permits Circle, Square {}
    record Circle(double r) implements Shape {}
    record Square(double side) implements Shape {}

    public static void main(String[] args) {
        patternMatchingRecord();

        // switchFinalEffectiveFinal();

        // enumMatching();
    }

    private static void patternMatchingRecord() {
        record Test(int a, int b) {
        }
        Test t = new Test(1, 2);

        //direct record pattern matching var or primitive
        switch (t) {
            case Test(int a, int b) when a==2-> System.out.println("Matched a == 2");
            case Test(var a, int b) when a==1-> System.out.println("Matched b == 3");
            //case Test(Integer a, int b) when a==1-> System.out.println("Matched b == 2"); // this fails, and if record had Integer then line 21 would fail
            default -> System.out.println("No match");
        }

        //Pattern matching works for if too

        if(t instanceof Test(int a, int b)){
            System.out.println("Matched a == 2");
        }

        //default in pattern matching is mandatory, regardless of return type except if exhausted all cases

        //1-expression switch exhausted but if a case is removed then default need to exist
        Shape shape = new Circle(2);

        switch (shape) {
            case Circle c -> System.out.println("Circle with r = " + c.r());
            case Square s -> System.out.println("Square with side = " + s.side()); // if removed then compile type error
            // ✅ No default needed, all Shape types are covered
        }

        //2-statement switch fails if default is removed
        switch (shape) {
            case Circle c :{
                System.out.println("Circle with r = " + c.r());
            }
            default:
            //case Square s -> System.out.println("Square with side = " + s.side()); // if removed then compile type error
            // ✅ No default needed, all Shape types are covered
        }


        //null case
        Shape shape2 = null;
        switch (shape2){
            case Circle(double r) when r > 0 -> System.out.println("Circle with r = " + r);
            case null -> System.out.println("Null shape");
            default -> System.out.println("Wrong shape");
        }
    }

    private static void switchFinalEffectiveFinal() {
        int a = 1;
        a = 0; //works
        final int g = 0; //if final is removed it does not work, must be final to add in case!
        switch (a) {
            case g:
                System.out.println("0");
                System.out.println("0");
                return;
            case 1:
                System.out.println("1");
        }

        System.out.println("reached");

        a = 12;
    }

    enum Season {SPRING, SUMMER, FALL, WINTER}
    private static void enumMatching() {

        Season season = Season.SPRING;

        System.out.println(switch (season) {
            case Season.SPRING -> "Matched b == 2"; //from java 21+ we can also specify only Name or Enum.Name !
            case SUMMER -> "Matched b == 2";
            default -> "No match"; //if removed does not compile
        });

        switch (season) {
            case Season.SUMMER -> System.out.println("Matched b == 2");
            //default -> System.out.println("No match"); //compiles without it because it does not return a variable.
        }
    }
}
