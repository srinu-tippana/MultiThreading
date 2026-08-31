package arisesolutions;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class CyclicBarrier{
    int parties;
    List<Thread> threadRunnerList;
    static int  counter =0;

    CyclicBarrier(int parties){
        this.parties = parties;
    }

    public void barrierMethod(Thread thread,int parties) throws InterruptedException {
        threadRunnerList =  new ArrayList<Thread>();
        synchronized (this){
            System.out.println(thread.getName());
            threadRunnerList.add(thread);
            // here i am at the barrier
            if(counter < parties){
                System.out.println(counter+" "+parties);
                System.out.println("theread consumer"+thread.getName());
                await(parties);
                thread.wait();
            }else{
                System.out.println("thread left unconsumed"+thread.getName());
            }
            if(counter == parties){
                thread.notifyAll();
            }

        }
    }

    public  static  void await(int parties){
        counter+=1;

    }
}


class ThreadRunner implements  Runnable{

    CyclicBarrier cyclicBarrier;

    ThreadRunner(CyclicBarrier cyclicBarrier){
        this.cyclicBarrier = cyclicBarrier;
    }

    @Override
    public void run() {

        try {
            cyclicBarrier.barrierMethod( new Thread(),5);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

public class ThreadExecutorExample {
    public static void main(String[] args){

        CyclicBarrier  barrier = new CyclicBarrier(5);
        ThreadRunner threadRunner = new ThreadRunner(barrier);
        ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(5,8,1, TimeUnit.SECONDS, new ArrayBlockingQueue<>(8));
        for(int i=0;i<5;i++){
            poolExecutor.submit(threadRunner);
        }
        poolExecutor.shutdown();
    }
}
