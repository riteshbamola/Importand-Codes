import java.util.Scanner;
import java.util.stream.Stream;
import java.util.Arrays;
import java.util.*;
public class Rev {


    static void reverse(String word)
    {
        char []arr = word.toCharArray();


    int i=0;
    int j= word.length()-1;


    while(i<j){
        char temp = arr[i];
        arr[i]= arr[j];
        arr[j]= temp;
        i++;
        j--;
    }


    System.out.println(new String(arr));
        

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String word = sc.next();
        

        StringBuilder ans = new StringBuilder(word);
        String res = ans.substring(1, 3);
       


        // char [] arr = word.toLowerCase().toCharArray();

        // String newString = new StringBuilder(word).reverse().toString();




        // System.out.println(newString);

        // Arrays.sort(arr);

        // System.out.println(new String(arr));

    }
    
}
