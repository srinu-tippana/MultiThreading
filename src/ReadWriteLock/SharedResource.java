package ReadWriteLock;

import java.util.concurrent.locks.ReadWriteLock;

public class SharedResource {

    boolean isAvailable  = false;
    public void produce(ReadWriteLock lock){
        try{
            lock.readLock().lock();
            System.out.println("Read Lock acquired by :"+Thread.currentThread().getName());
            isAvailable = true;
        }catch(Exception e){

        }
        finally {
            lock.readLock().unlock();
            System.out.println("Read lock release by :"+ Thread.currentThread().getName());
        }
    }

    public void consume(ReadWriteLock lock){
        try{
            lock.writeLock().lock();
            System.out.println("Write lock is acquired by :"+ Thread.currentThread().getName());
            isAvailable = false;
        }catch (Exception e){

        }

        finally {
            lock.writeLock().unlock();
            System.out.println("Write lock released by"+ Thread.currentThread().getName());
        }
    }
}
