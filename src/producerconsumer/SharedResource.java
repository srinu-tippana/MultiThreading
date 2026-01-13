package producerconsumer;

public class SharedResource {

    boolean itemAvailable = false;

    public  synchronized void addItem(){
        itemAvailable = true;
        System.out.println("Item added by:"+ Thread.currentThread().getName());
        notifyAll();
    }

    public synchronized  void consumeItem(){

        System.out.println("ConsumeItem method invoked by"+Thread.currentThread().getName());
        while(!itemAvailable){
            try{
                System.out.println("Thread"+Thread.currentThread().getName()+"is waiting now");
                wait();
            }catch (Exception e){

            }
        }
        System.out.println("Consumed Item");
        itemAvailable=false;
    }
}
