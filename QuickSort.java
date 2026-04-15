import java.util.Scanner;

public class QuickSort {

    public static int partition(int start,int end,int[]arr){
        int idx=start-1;
        int pivot = arr[end];

        for(int i=start;i<end;i++){
            if(arr[i]<=pivot){
                idx++;
                int temp = arr[i];
                arr[i]= arr[idx];
                arr[idx]= temp;

            }
        }

       int temp = arr[end];
        arr[end]= arr[idx+1];
        arr[idx+1]= temp;
        return idx+1;
    }
    public static void quickSort(int []arr,int i,int j){
        if(i>=j)return;

        int pivot = partition(i, j, arr);
        quickSort(arr, i, pivot-1);
        quickSort(arr, pivot+1, j);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 5;
        int[] arr = new int[n];

        System.out.println("Enter the numbers");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
    }
}
