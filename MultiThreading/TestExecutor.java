package MultiThreading;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
class Task implements Runnable{
    @Override
    public void run(){
        int taskno = (int) (Math.random() * 10.0);
        System.out.println("Running : "+ taskno +" Thread Name : "+ Thread.currentThread().getName());
    }
}

public class TestExecutor {

    public static void main(String[] args) {
        ExecutorService service = Executors.newFixedThreadPool(10);

        for(int i=0;i<100;i++){
            service.execute(new Task());
        }

        System.out.println("Thread name : " + Thread.currentThread().getName());

    }
}