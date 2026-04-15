package MultiThreading;
import java.util.*;

class BlockingQueue {
    private Queue<Integer>q;
    private int capacity;
    
    
    public BlockingQueue(int capacity){
        q = new LinkedList<>();
        this.capacity=capacity;
    }

    public boolean add(int n){
        if(q.size() == capacity){
            try{
                q.wait();
            }catch(InterruptedException ex){
                ex.printStackTrace();
            }
        }
        q.add(n);
        q.notifyAll();  //notify the waiting threads waiting to pop
        return true;
    }

    public int remove(){
        if(q.size() == 0){
            try{
                q.wait();

            }catch(InterruptedException ex){
                ex.printStackTrace();
            }
        }

        int el = q.poll();
        q.notifyAll();  //notify thread waiting to add element
        return el;
    }



}
