import java.util.Arrays;
import java.util.Scanner;

public class Gcd{

    static int gcd(int a,int b) { return b==0 ? a: gcd(b,a%b);   }
    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);

        // System.out.println("Enter Numbers");
        // int a = sc.nextInt();
        // int b = sc.nextInt();

        // System.out.println(gcd(a,b));
        // System.out.println((a*b)/gcd(a,b));



        //armstrong number

    //     int number = 8208;
    //     int n=0;

    //     for(int i=number; i>0; i=i/10){
    //         n++;
    //     }

    //     int original = number;
    //     int sum =0;
    //     while(original!=0){
    //         int rem = original % 10;
    //         sum += Math.pow(rem, n);
    //         original/=10;
    //     }

    //     String  ans= (number == sum) ? "Yes": "No";
    //     System.out.println(ans);
    // }



    String word = sc.nextLine();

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
        sc.close();
    
    }
}