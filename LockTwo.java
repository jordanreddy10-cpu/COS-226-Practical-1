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

