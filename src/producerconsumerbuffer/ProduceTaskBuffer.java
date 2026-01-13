package producerconsumerbuffer;

public class ProduceTaskBuffer implements  Runnable{

    SharedResourceBuffer sharedResourceBuffer;

    ProduceTaskBuffer(SharedResourceBuffer sharedResourceBuffer){
        this.sharedResourceBuffer = sharedResourceBuffer;
    }

    @Override
    public  void run(){
        System.out.println("Currently in  Producer Thread ");
        try{
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        try {
            for(int i=0;i<5;i++){
                sharedResourceBuffer.produceItem(i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
