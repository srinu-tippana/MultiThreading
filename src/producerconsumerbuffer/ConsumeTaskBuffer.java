package producerconsumerbuffer;

public class ConsumeTaskBuffer implements Runnable {

    SharedResourceBuffer sharedResourceBuffer;

    ConsumeTaskBuffer(SharedResourceBuffer sharedResourceBuffer){
        this.sharedResourceBuffer = sharedResourceBuffer;
    }

    @Override
    public void run(){
        System.out.println("Currently in Consumer Thread");
        try {
            for(int i=0;i<5;i++){
                sharedResourceBuffer.consumeItem();
            }
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
