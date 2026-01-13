package Atomic;

import java.util.concurrent.atomic.AtomicInteger;

public class SharedResource {
    /* int  counter = 0;
    public void increment(){
        System.out.println("Current Thread :"+ Thread.currentThread().getName() + " Counter value before increment :"+ counter);
        counter++;
    }

    public  int getCounter(){
        return counter;
    } */
    AtomicInteger counter = new AtomicInteger(0);
    public void increment(){
        System.out.println("Current Thread :"+ Thread.currentThread().getName() + " Counter value before increment :"+ counter.get());
        counter.incrementAndGet();
    }

    public  int getCounter(){
        return counter.get();
    }

}
