package MultiThreading;
import java.util.*;
public class Second {
    

    public static void main(String[] args) {
        Thread t1 = new Thread(new Runnable() {
        @Override
        public void run(){
            System.out.println("RUnning from "+ Thread.currentThread().getId());
        }
    });


    //lamda version
    Thread t2 = new Thread(()-> {
        System.out.println("RUnning from "+ Thread.currentThread().getId());
    });

    t1.start();
    t2.start();

    }
}
