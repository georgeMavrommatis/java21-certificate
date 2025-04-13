package CERTIFCATE;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * AtomicInteger and volatile difference.
 */
public class RunnableCallable {
    static volatile int a = 0;
    static AtomicInteger counter = new AtomicInteger();

    public static void main(String... args) throws Exception {
        //testRunnable();

        testCallable();

    }

    private static void testRunnable() {
        Runnable r = () -> {
            for (int i = 0; i < 100000; i++) {
                System.out.println("counter: "+counter.incrementAndGet());
                System.out.println("a: " + ++a);
            }
        };

        Runnable r2 = () -> {
            for (int i = 0; i < 100000; i++) {
                System.out.println("counter: "+counter.incrementAndGet());
                System.out.println("a: "+ ++a);
            }
        };

        Thread t = new Thread(r);
        Thread t2 = new Thread(r2);
        System.out.println("r run");
        r.run(); //blocking
        //t.start();
        System.out.println("r2 run");
        r2.run();//blocking
        //t2.start();
    }

    private static void testCallable() throws Exception {
        Callable<String> c1 = () -> {
            for (int i = 0; i < 100000; i++) {
                System.out.println("counter: " + counter.incrementAndGet());
                System.out.println("a: " + ++a);
            }
            return "Callable 1 finished";
        };

        Callable<String> c2 = () -> {
            for (int i = 0; i < 100000; i++) {
                System.out.println("counter: " + counter.incrementAndGet());
                System.out.println("a: " + ++a);
            }
            return "Callable 2 finished";
        };

        ExecutorService executor = Executors.newFixedThreadPool(2);

        System.out.println("c1 submit");
        Future<String> future1 = executor.submit(c1);

        System.out.println("c2 submit");
        Future<String> future2 = executor.submit(c2);

        // Wait for completion and print result
        System.out.println(future1.get());
        System.out.println(future2.get());

        executor.shutdown();

    }
}
