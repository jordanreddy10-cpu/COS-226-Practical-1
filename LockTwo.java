import java.io.*;


//defining a class that implements runnable which will be used to 
//create a runnable object that will be passed as a parameter for an instance of the Thread class
class TwoThreads implements Runnable{
    private Lock thelock;
    private static int counter = 0;
    TwoThreads(Lock l){
        this.thelock = l;
    }

    public void run(){//runs when .start() is called on a Thread instance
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

//implementation of LockTwo 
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

