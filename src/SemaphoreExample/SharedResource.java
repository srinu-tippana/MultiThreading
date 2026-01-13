package SemaphoreExample;

import java.util.concurrent.Semaphore;

public class SharedResource {
    boolean isAvailable = false;
    Semaphore semaphore = new Semaphore(2);
    public void produce(){
        try{
            semaphore.acquire();
            isAvailable = true;

            System.out.println("Lock acquired by producer."+Thread.currentThread().getName());
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            semaphore.release();
            System.out.println("Semaphore released by producer."+ Thread.currentThread().getName());

        }
    }
}
