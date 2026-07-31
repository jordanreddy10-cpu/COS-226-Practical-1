public class Main {
    public static void main(String[] args) {
        LockTwo testlock = new LockTwo();
        TwoThreads x = new TwoThreads(testlock);
        TwoThreads y = new TwoThreads(testlock);

        Thread t1 = new Thread(x);
        Thread t2 = new Thread(y);

        t1.start();
        t2.start();
    }
    
}
