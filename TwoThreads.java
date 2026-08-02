//definition of a class that implements runnable
//This allows for the creation of a runnable object which will be passed as a paramenter into a Thread instance
public class TwoThreads implements Runnable{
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
