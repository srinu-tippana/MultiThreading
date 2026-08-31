package completablefutureexample;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class FutureExampleCustomRunnable {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2,4,1, java.util.concurrent.TimeUnit.MINUTES,
                new ArrayBlockingQueue<>(2), Executors.defaultThreadFactory(), new ThreadPoolExecutor.AbortPolicy());

        List<Integer> output = new ArrayList<>();

        Future<List<Integer>> futureObject = threadPoolExecutor.submit(new MyRunnable(output), output);

        CompletableFuture .completedFuture("Done").thenRun(()->{
            System.out.println("Task processed by " + Thread.currentThread().getName());
        });



        try{
            List<Integer> result = futureObject.get();
            System.out.println(result);

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println(output);


        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Hello";
        }, threadPoolExecutor);

        System.out.println(future.get());



        CompletableFuture<String> asyncTask1 = CompletableFuture.supplyAsync(() -> {

            return "Async Task 1";
        }, threadPoolExecutor).thenApply(result -> {
            return result + " - Processed";
        });

        System.out.println(asyncTask1.get());
        /*  thencompose and then composeAsync are used to chain multiple asynchronous tasks together. thenCompose is used when the next task depends on the result of the previous task, while thenComposeAsync is used when the next task can be executed independently of the previous task. */




    }
}
