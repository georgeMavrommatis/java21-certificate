package test.innerclass;

public class InnerStaticClassOrder {

    public static void createShippingmode(String description){
        new ShippingMode(description);
    }

    /*static maes the context static*/
    private static class ShippingMode{
       private String shippingmode;

        public ShippingMode(String shippingmode) {
            this.shippingmode = shippingmode;
        }
    }
}
