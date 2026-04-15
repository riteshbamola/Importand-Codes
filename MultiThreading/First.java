package MultiThreading;
import java.util.*;

class ThreadClass extends Thread{
    @Override
    public void run(){

        System.out.println("Running by : "+ Thread.currentThread().getId());
    }
}

public class First {
    public static void main(String[] args) {
        Thread thread1 = new ThreadClass();
        System.out.println("Main running");
        // Thread thread2 = new ThreadClass();
        // thread1.setDaemon(true);
        thread1.start();
        System.out.println("Main exiting");
        // thread2.start();
    }
   

}
