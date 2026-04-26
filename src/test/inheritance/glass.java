package test.inheritance;

public interface glass extends Water{


    default void giveGlassTapWater(){
        makeTapWater();
        System.out.println("give glass tap water.");
    }

    default void makeTapWater(){
        System.out.println("makeTapWater");
    }


}
