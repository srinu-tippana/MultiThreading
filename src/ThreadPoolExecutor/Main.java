package ThreadPoolExecutor;

import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) {
//        ThreadPoolExecutor  threadPoolExecutor =  new ThreadPoolExecutor(2,4,10, TimeUnit.MINUTES,
//                new ArrayBlockingQueue<>(2), new CustomThreadFactory(), new ThreadPoolExecutor.DiscardPolicy());

        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2,4,1, TimeUnit.MINUTES,
                new ArrayBlockingQueue<>(2), new CustomThreadFactory(), new CustomRejectHandler());

        for( int i=0;i<=13;i++){
            threadPoolExecutor.submit(() ->{
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Task priocessed by"+ Thread.currentThread().getName());
            });
        }

        threadPoolExecutor.shutdown();

    }
}

class CustomThreadFactory implements ThreadFactory {

    public Thread newThread(Runnable runnable){
        Thread th = new Thread(runnable);
        th.setPriority(Thread.NORM_PRIORITY);
        th.setDaemon(false);

        return th;
    }
}

class CustomRejectHandler implements RejectedExecutionHandler {
    @Override
    public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
        System.out.println("Task " + r.toString() + " rejected from " + executor.toString());
    }
}