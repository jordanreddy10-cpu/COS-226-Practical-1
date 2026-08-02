# COS-226-Practical-1

## How to use

### Compiling the code
To compile the code go to the folder where all of the .java files are located, then oppen your terminal and run the command: javac *.java

### Running the code
Once the code has been compiled run this command: java Main

### Testing different locks
By defualt the Main.java file will show Petersons alogirthm working. (2 Threads that each count to 10 resulting in a displayed counter that ends at 20)
To run LockOne or LockTwo, you need to uncomment where that lock is created e.g. uncommenting: Lock lock = new LockOne(); when you want to run LockOne and then commenting any other creation of a lock e.g. commenting: Lock lock = new Peterson();
This is so there is always only 1 lock object created, and tested at a time. 