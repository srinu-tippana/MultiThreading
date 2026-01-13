package StampedLock;

import javax.swing.plaf.TableHeaderUI;

public class Main {

    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();

        Thread thread = new Thread(() ->{
            sharedResource.produce();

        });

        Thread thread1 = new Thread(() ->{
            sharedResource.consume();
        });

        thread.start();
        thread1.start();
    }
}
