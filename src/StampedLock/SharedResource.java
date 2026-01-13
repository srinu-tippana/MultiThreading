package StampedLock;

import java.util.concurrent.locks.StampedLock;

public class SharedResource {

    boolean isAvailable = false;
    int a =10;
    StampedLock lock = new StampedLock();
    /*public void produce(){
        long stamp = lock.readLock();
        try{
            System.out.println("Read lock acquired by:"+Thread.currentThread().getName());
            isAvailable = true;
            Thread.sleep(6000);
        }catch (Exception e){

        }
        finally {
            lock.unlockRead(stamp);
            System.out.println("Read lock release by"+Thread.currentThread().getName());
        }

    }

    public void consume(){
        long stamp = lock.writeLock();
        try{
            System.out.println("Write lock acquired by:"+Thread.currentThread().getName());
            isAvailable = false;
        } catch (Exception e){

        }

        finally {
            lock.unlockWrite(stamp);
            System.out.println("Write lock release by"+Thread.currentThread().getName());
        }

    }*/

    //  this is optimistic locking
    public void produce(){
        long stamp = lock.tryOptimisticRead();
        try{
            System.out.println("Taken optimistic lock");
            a=11;
            Thread.sleep(6000);
            if(lock.validate(stamp)){
                System.out.println("Updated optimistically by :"+Thread.currentThread().getName());
            }else{
                System.out.println("Could not update optimistically  by :"+Thread.currentThread().getName());
                System.out.println("Performing rollback operation");
                a =10;
            }

        }
        catch (Exception e){

        }
    }

    public  void  consume(){
        long stamp = lock.writeLock();
        System.out.println("Write lock acquired by:"+Thread.currentThread().getName());
        try{
            a =9;
            System.out.println("Performing work");
        } catch (Exception e){

        }

        finally {
            lock.unlockWrite(stamp);
            System.out.println("Write lock release by"+Thread.currentThread().getName());
        }

    }
}
