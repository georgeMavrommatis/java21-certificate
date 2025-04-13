package CERTIFCATE;

public class Virtual_PlatformThreads {

    public static void main(String[] args) throws InterruptedException {

        Runnable task = () -> {
            System.out.println(Thread.currentThread());
            try {
                Thread.sleep(1000); // Simulates blocking
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };
        System.out.println("Platform->");
        // Platform thread
        Thread platformThread = new Thread(task);
        platformThread.start();
        platformThread.join(); // join() blocks the code here until thread finishes
        System.out.println("Virtual->");
        // Virtual thread (Java 21)
        Thread virtualThread = Thread.ofVirtual().start(task);
        virtualThread.join(); // join() blocks the code here until thread finishes
        System.out.println("Virtual2->");
        // Virtual thread (Java 21)
        Thread virtualThread2 = Thread.ofVirtual().start(task);
        virtualThread2.join(); // join() blocks the code here until thread finishes
    }
}
