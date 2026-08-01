public class LockOne implements Lock {
    // volatile boolean array so thread updates are immediately visible
    private final boolean[] flag = new boolean[2];

    @Override
    public void lock() {
        int i = (int) (Thread.currentThread().getId() % 2);
        int j = 1 - i;

        flag[i] = true; //announce intent to enter critical section
        
        while (flag[j]) {
            //spin / busy-wait while the other thread wants to enter
        }
    }

    @Override
    public void unlock() {
        int i = (int) (Thread.currentThread().getId() % 2);
        flag[i] = false; //announce exit
    }
}