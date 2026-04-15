import java.util.*;
public class SelectionSort {
    
    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
          int []arr = new int[5];
          int n=5;
          System.out.println("Enter Numbers");
          for(int i=0;i<n;i++){
            arr[i]= sc.nextInt();
          }

          int minIndex=-1;
          for(int i=0;i<n-1;i++){
            minIndex=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[minIndex]){
                    minIndex=j;
                }
            }
            if(minIndex!=i){
                    int temp= arr[i];
                    arr[i]=arr[minIndex];
                    arr[minIndex]=temp;
                }
        }


        System.out.println(Arrays.toString(arr));
    }
    
}
