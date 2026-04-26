package test.inheritance;

public interface Water {

    static void makeWater() {
        System.out.println("Water is created");
    }

    private static void makeMineralWater(){

        System.out.println("Mineral Water is created");
    }

    private void foo(){
        makeWater();
    }

    default Number makeTableWater(){
        makeWater();
        System.out.println("Table Water is created");
        return null;
    }

    default void makeTableWater2(){
        System.out.println("Table Water is created");
    }

    abstract void makeTapWater();
    public void makeSeaWater();
}
