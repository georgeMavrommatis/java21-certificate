package test.initializers;

public class StaticVsInstanceInitialiser {
    static final private   String leftRope ;

    static {
        leftRope = "leftRope";
    }

    public class Staticinitialiser{
        public static int i = 0;
        public int i2 = 0;
        String  s = leftRope;
        static{
            i=10;
        }

    }

    public static class InstanceInitialiser{
        public static int i = 0;
        public int i2 = 0;

        {
            i=10;
            i2=10;
        }

    }

    public static void main(String[] args) {
        System.out.println("Staticinitialiser: "+Staticinitialiser.i);
        System.out.println("InstanceInitialiser: "+InstanceInitialiser.i);

        System.out.println("new nstanceInitialiser: " + new InstanceInitialiser().i);
        System.out.println("new InstanceInitialiser: " + new InstanceInitialiser().i2);
    }
}
