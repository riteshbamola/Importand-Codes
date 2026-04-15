import java.util.*;
public class BubbleSort {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int []arr = new int[5];
        System.out.println("Enter Numbers ");
        for(int i=0;i<5;i++){
            arr[i] = sc.nextInt();
        }
        int n=5;
        boolean flag = false;
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    flag = true;
                    int temp = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]= temp;
                }
            }
            if(!flag){
                System.out.println("Already Sorted");
                break;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
    
}
