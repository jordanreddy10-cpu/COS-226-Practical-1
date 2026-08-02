public class Main {
    public static void main(String[] args) {
        //Lock lock = new LockOne();
        Lock lock = new LockTwo();
        //Lock lock = new Peterson();

        //execute(lockTwo);
        execute(lock);
    }


    public static void execute(Lock lock){
        Lock test = lock;
        TwoThreads x = new TwoThreads(test);
        TwoThreads y = new TwoThreads(test);
        Thread t1 = new Thread(x);
        Thread t2 = new Thread(y);

        t1.start();
        t2.start();

}
    
}




