package producerconsumer;

import java.util.PrimitiveIterator;

public class Main {

    public static void main(String[] args) {

        SharedResource sharedResource = new SharedResource();
        ProduceTask produceTask = new ProduceTask(sharedResource);
        ConsumeTask consumeTask = new ConsumeTask(sharedResource);

        Thread thread = new Thread(produceTask);
        Thread thread2 = new Thread(consumeTask);

        thread.start();
        thread2.start();
    }
}
