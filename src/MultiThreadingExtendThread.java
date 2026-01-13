class MutliThread extends Thread{
    @Override
    public void run(){
        System.out.println("Thread is extended");
    }
}

public class MultiThreadingExtendThread {

    public static void main(String[] args){
        MutliThread thread = new MutliThread();
        thread.start();
    }
}
