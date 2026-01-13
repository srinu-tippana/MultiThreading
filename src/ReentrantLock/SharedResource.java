package ReentrantLock;

import java.util.concurrent.locks.ReentrantLock;

public class SharedResource {

    boolean isAvailable = false;

    public void produce(ReentrantLock lock){
        try{
          lock.lock();
          System.out.println("ReentraantLock acquired by : "+Thread.currentThread().getName());
          System.out.println(lock.isHeldByCurrentThread());
          isAvailable = true;
          Thread.sleep(4000);
        }catch (Exception e){

        }
        finally {
            if(lock.isHeldByCurrentThread()){
                lock.unlock();
                System.out.println("Lock release by:"+Thread.currentThread().getName());
            }

        }
    }
}
