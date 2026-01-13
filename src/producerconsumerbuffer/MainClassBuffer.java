package producerconsumerbuffer;

public class MainClassBuffer {


    public static void main(String[] args) {
        SharedResourceBuffer sharedResourceBuffer = new SharedResourceBuffer();
        ProduceTaskBuffer produceTaskBuffer = new ProduceTaskBuffer(sharedResourceBuffer);
        ConsumeTaskBuffer consumeTaskBuffer = new ConsumeTaskBuffer(sharedResourceBuffer);

//        Thread thread1 = new Thread(()-> {
//            try {
//                sharedResourceBuffer.produceItem(2);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        });
//        Thread thread2 = new Thread(() -> {
//            try {
//                sharedResourceBuffer.consumeItem();
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        });
        Thread thread1 = new Thread(produceTaskBuffer);
        Thread thread2 = new Thread(consumeTaskBuffer);

        thread1.start();
        thread2.start();
    }
}
