package test.records;

public record myRecord(boolean fun){
//    @Override public boolean fun() { return false; }


    protected final class f{

    }

    record g(){

    }

    @Override
    public boolean fun() {
        return fun;
    }

    enum Flavors {
        VANILLA, CHOCOLATE, STRAWBERRY;
        static final Flavors DEFAULT = STRAWBERRY;
        }
    public static void main(String[] args) {
        for(final var e : Flavors.values())

            System.out.print(e.ordinal()+" ");
    }

}
