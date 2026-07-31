class Peterson implements Lock
{
    //setting up a way to get the threadIDs
    private static int count = 0;

    private static ThreadLocal<Integer> t_id = new ThreadLocal<Integer>() 
    {
        /*this is so when we initally create a thread the first created thread will use the initialValue
        and return 0 since we use the post-crement operator
        If another thread is created before the first thread unlocks it will use the initialValue
        Which i now 1 */
        
        @Override
        protected Integer initialValue()
        {
            return count++;
        }
    };
    
    //this is just to access the initialValue integer
    public int getCount()
    {
        return t_id.get();
    }

    //implementing the algorithm
    volatile boolean[] flag = new boolean[2];
    volatile int  victim;

    @Override
    public void lock()
    {
        int i = getCount();
        int j = 1-i;
        flag[i] = true;
        victim = i;
        while (flag[j] && victim == i) {}; //busy wait
    }    

    @Override
    public void unlock()
    {
        int i = getCount();
        flag[i] = false;
    }    
}
