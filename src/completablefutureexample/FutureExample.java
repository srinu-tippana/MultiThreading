package completablefutureexample;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class FutureExample {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2,4,1, java.util.concurrent.TimeUnit.MINUTES,
                new ArrayBlockingQueue<>(2), Executors.defaultThreadFactory(), new ThreadPoolExecutor.AbortPolicy());

        Future<?> futureObject1 = threadPoolExecutor.submit(() -> {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Task processed by " + Thread.currentThread().getName());
        });
        try{
            Object object = futureObject1.get();
            System.out.println(object == null);

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        List<Integer> output = new ArrayList<>();
        Future<List<Integer>> futureObject2 = threadPoolExecutor.submit(() ->{
            output.add(100);
            System.out.println("Task processed by " + Thread.currentThread().getName());
        }, output);
        try{
            List<Integer> result = futureObject2.get();
            System.out.println(result);

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        List<Integer> output2 = new ArrayList<>();
        Future<List<Integer>> futureObj = threadPoolExecutor.submit( () ->{
            output2.add(200);
            return output2;
        });
        try{
            List<Integer> result = futureObj.get();
            System.out.println("the result"+result);

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        // this will be comsidered as callable as we are returning here
    }
}
