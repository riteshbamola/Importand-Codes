import java.util.*;

public class MergeSort {

    public static void merge(int[] arr, int i, int mid, int j) {

        int[] arr1 = new int[mid - i + 1];
        int[] arr2 = new int[j - mid];

      
        for (int x = 0; x < arr1.length; x++) {
            arr1[x] = arr[i + x];
        }

       
        for (int x = 0; x < arr2.length; x++) {
            arr2[x] = arr[mid + 1 + x];
        }

        int idx1 = 0, idx2 = 0;
        int k = i;

        while (idx1 < arr1.length && idx2 < arr2.length) {
            if (arr1[idx1] <= arr2[idx2]) {
                arr[k++] = arr1[idx1++];
            } else {
                arr[k++] = arr2[idx2++];
            }
        }

        while (idx1 < arr1.length) {
            arr[k++] = arr1[idx1++];
        }

        while (idx2 < arr2.length) {
            arr[k++] = arr2[idx2++];
        }
    }

    public static void mergeSort(int[] arr, int i, int j) {
        if (i >= j) return;

        int mid = i + (j - i) / 2;

        mergeSort(arr, i, mid);
        mergeSort(arr, mid + 1, j);

        merge(arr, i, mid, j);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 5;
        int[] arr = new int[n];

        System.out.println("Enter the numbers");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        mergeSort(arr, 0, n - 1);

        System.out.println(Arrays.toString(arr));
    }
}