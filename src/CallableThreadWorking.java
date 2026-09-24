import java.util.concurrent.*;

public class CallableThreadWorking {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        Callable<Integer> task = () -> {
            System.out.println("Task running...");
            return 100 + 200;
        };

        Future<Integer> future = executor.submit(task);

        Integer result = future.get();

        System.out.println("Result: " + result);

        executor.shutdown();

    }
}
