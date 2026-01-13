package producerconsumerbuffer;

import java.util.LinkedList;
import java.util.Queue;

public class SharedResourceBuffer {

    Queue<Double> sharedQueue = new LinkedList<>();

    public synchronized void produceItem(int element) throws InterruptedException {

        if(!isFull()){
            sharedQueue.offer(Math.random());
            System.out.println("Item produced successfully");
            notifyAll();
        }else{
            System.out.println("Queue is full cannot produce more at the moment");
            wait();
        }

    }

    public synchronized void consumeItem() throws InterruptedException {
        if(!isEmpty()){
            sharedQueue.poll();
            System.out.println("Item consumed successfully");
            notifyAll();
        }else{
            System.out.println("Queue is empty ");
            wait();
        }
    }

    public boolean isEmpty(){
        return sharedQueue.isEmpty();
    }

    public boolean isFull(){
        int capacity = 5;
        return  sharedQueue.size()== capacity;
    }


}
