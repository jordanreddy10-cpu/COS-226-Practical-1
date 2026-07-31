public class Main {
    public static void main(String[] args) {
        //Lock lockOne = new LockOne()
        //Lock lockTwo = new LockTwo();
        Lock lockP = new Peterson();

        //execute(lock);
        execute(lockP);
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




