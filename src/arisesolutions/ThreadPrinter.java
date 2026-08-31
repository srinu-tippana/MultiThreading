package arisesolutions;

class NumberPrinter{
    private int number = 1;
    private final int limit = 10;
    private int turn = 1;

    public synchronized void printNumber(int threadNumber){
        while(number <= limit){
            while(turn != threadNumber && number <=  limit){
                try{
                    wait();
                }catch (InterruptedException exception){
                    Thread.currentThread().interrupt();
                }
            }

            if (number > limit) {
                notifyAll();
                return;
            }
            System.out.println("T" + threadNumber + ": " + number);

            number++;

            // T1 -> T2 -> T3 -> T1
            turn++;

            if (turn > 3) {
                turn = 1;
            }

            notifyAll();

        }
    }
}

public class ThreadPrinter {

    public static void main(String[] args){

        NumberPrinter numberPrinter = new NumberPrinter();
        Thread t1 = new Thread(() -> numberPrinter.printNumber(1));
        Thread t2 = new Thread(() -> numberPrinter.printNumber(2));
        Thread t3 = new Thread(() -> numberPrinter.printNumber(3));

        t1.start();
        t2.start();
        t3.start();
    }
}
