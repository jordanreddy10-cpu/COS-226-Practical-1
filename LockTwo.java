import java.io.*;

class TwoThreads implements Runnable{
    private Lock thelock;
    private static int counter = 0;
    TwoThreads(Lock l){
        this.thelock = l;
    }

    public void run(){//when the thread gets goin
        for (int i = 0; i < 10; i++) {
        thelock.lock();
        
        try { 
            Thread.sleep(200); 
        } catch (Exception e) {
            System.out.println(e);
        }
        
        counter++;
        System.out.println("Counter: " + counter);
        
        thelock.unlock();
    }
    }
}

public class LockTwo implements Lock{
    private volatile long victim;

    public void lock(){
        victim = Thread.currentThread().getId();
        while(victim == Thread.currentThread().getId()){
            System.out.println("Thread " + victim + " is waiting for lock to release");
        }
        System.out.println("Thread " + Thread.currentThread().getId() + " has the lock");
    }

    public void unlock(){

    }

}

