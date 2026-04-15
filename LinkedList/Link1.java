package LinkedList;
import java.util.*;

public class Link1 {
        public static void main(String[] args) {
            
            Queue<Integer> q = new LinkedList<>();

    
            Map<Integer,Integer> map = new HashMap<>();

            map.put(1, 23);

            map.put(2,213);

            map.put(3, 232);

            map.put(4, 34);

            for(Map.Entry<Integer,Integer> entry : map.entrySet()){
                System.out.println(entry.getKey() + "->" + entry.getValue());
            }
            for(Integer ent : map.keySet()){
                System.out.println(ent + "->" +map.get(ent));

            }
            System.out.println(map.getOrDefault(1, 0));
           
        }    
}
