class MultiThreadingLearning implements Runnable{

    @Override
    public void run() {
        System.out.println("code executed by Thread");
    }
}
public class MultiThread1 {
    public static void main(String[] args) {
        MultiThreadingLearning multiThreadingLearning = new MultiThreadingLearning();
        Thread thread = new Thread(multiThreadingLearning);
        thread.start();
        

    }
}
