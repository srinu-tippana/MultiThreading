package ReentrantLock;


import java.util.concurrent.locks.ReentrantLock;

public class Main {

    public static void main(String[] args){
        SharedResource sharedResource = new SharedResource();
        ReentrantLock lock =  new ReentrantLock();
        Thread thread =  new Thread(()->{
            sharedResource.produce(lock);
        });

        SharedResource sharedResource1 = new SharedResource();

        Thread thread1 = new Thread(()->{
            sharedResource1.produce(lock);
        });

        thread.start();
        thread1.start();
    }
}
