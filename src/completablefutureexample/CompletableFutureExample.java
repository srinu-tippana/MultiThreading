package completablefutureexample;


import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

public class CompletableFutureExample {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4,4,1, java.util.concurrent.TimeUnit.MINUTES,
                new java.util.concurrent.ArrayBlockingQueue<>(2), java.util.concurrent.Executors.defaultThreadFactory(), new ThreadPoolExecutor.AbortPolicy());
        CompletableFuture<String> asyncTask1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Task processed by " + Thread.currentThread().getName());
            return "Hello";
        }, threadPoolExecutor) .thenApplyAsync(result -> {
            System.out.println("Task processed by " + Thread.currentThread().getName());
            return result + " - Processed";
        });

        System.out.println(asyncTask1.get());


        CompletableFuture<String> asyncTask2 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Task processed by " + Thread.currentThread().getName());
            return "Hello";
        }, threadPoolExecutor) ;

        CompletableFuture<String> completableFuture= asyncTask2.thenComposeAsync((String val) ->{
            return CompletableFuture.supplyAsync( () -> val +" world");
        });

        System.out.println(completableFuture.get());


    }
}
