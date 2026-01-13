package SuspendExample;

import com.sun.source.tree.TryTree;
import producerconsumerbuffer.SharedResourceBuffer;

public class Main {

    public  static void main(String[] args){

        SharedResource sharedResource = new SharedResource();
        System.out.println("Main thread Started");
        Thread thread1 = new Thread(()->{
            try{
               sharedResource.produce();
            }catch (Exception e){

            }
        });
        thread1.setName("thread1");
//        Thread thread2 = new Thread(() ->{
//            try{
//                sharedResource.produce();
//            }catch (Exception e){
//
//            }
//        });
        thread1.start();
//        thread2.start();
        try{
            System.out.println("Main thread is waiting for thread1 to finish now");
            thread1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Main thread is finishing its work");
        //thread1.suspend();

    }
}
