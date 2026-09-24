import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FuturABleThreads {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService pool = Executors.newFixedThreadPool(2);

        Future<Integer> future = pool.submit(() -> {
            Thread.sleep(2000);
            return 100;
        });

        System.out.println(future.isDone()); // false

        Integer result = future.get();       // waits

        System.out.println(result);          // 100
        System.out.println(future.isDone()); // true

        pool.shutdown();

    }
}
