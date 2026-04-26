package test.inheritance;

public class Service implements glass{
    boolean foo = false;

    @Override
    public Integer makeTableWater() {
        Water.makeWater();

        glass.super.makeTableWater();
        this.giveGlassTapWater();
        return null;
    }

    @Override
    public void makeTableWater2() {
        glass.super.makeTableWater2();
    }

    @Override
    public void makeSeaWater() {

    }

    @Override
    public void giveGlassTapWater() {
        glass.super.giveGlassTapWater();
    }

    @Override
    public void makeTapWater() {
        glass.super.makeTapWater();
    }

    public static void main(String[] args) {

        Service service = new Service();

        service.makeTableWater();
        service.makeTableWater2();
    }

    public boolean isFoo() {
        return foo;
    }
}
