package CERTIFCATE;

public class TryCatch {

    class MyResource implements AutoCloseable {

        public MyResource() {
            System.out.println("Resource opened.");
        }

        public void doSomething(boolean b) {
            if(b){
                throw new UnsupportedOperationException("Unable to doSomething.");
            }
            System.out.println("Doing something with the resource...");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("Unable to close resource.");
        }
    }

    public static void main(String[] args) {
        System.out.println(extracted());
    }

    private static String extracted() {
        TryCatch t = new TryCatch();
        try (MyResource resource = t.new MyResource()) {
            resource.doSomething(true);
        }catch (Exception e){

            System.out.println(e);
            return "2";
        }finally {
            System.out.println("Finally");
            //return "3";
        }
        return "1";
    }
}
