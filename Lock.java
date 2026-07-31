import java.io.*;

//we used an interface so that the different classes can implement 
//their own versions of lock and unlock


interface Lock {
    void lock(); 
    void unlock();
}