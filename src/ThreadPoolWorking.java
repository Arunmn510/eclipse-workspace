import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolWorking {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        // ExecutorService executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());

        ExecutorService executor = Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 5; i++) {
            int task = i;

            executor.submit(() -> {
                System.out.println("Task " + task + " executed by " + Thread.currentThread().getName());
            });
        }
        executor.shutdown();

    }
}
