package Streams;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
public class Streams1 {
    
    public static void main(String[] args) {
        
        List<Integer> list = Arrays.asList(1,2,4,6,7,8,19);


        int max = list.stream().max(Integer::compareTo).orElse(-1);
        int mini =list.stream().min(Integer::compareTo).orElse(-1);
        long count = list.stream().count();
        int sum = list.stream().mapToInt(Integer::intValue).sum();

        System.out.println(max + " " + mini + " "  + count);
        List<Integer> evenlist = list
                                .stream()
                                .filter((a)->a%2==0)
                                .collect(Collectors.toList());
        List<Integer>squareList = list
                                    .stream()
                                    .filter((a)->a%2==0)
                                    .map((a)-> a*=a)
                                    .collect(Collectors.toList());


        //filter to filter out // map to manipulate values
       System.out.println(list);
       System.out.println(evenlist);
       System.out.println(squareList);
    
       


    }

}
