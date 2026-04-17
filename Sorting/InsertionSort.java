import java.util.Arrays;
import java.util.Scanner;

public class InsertionSort {
    public static void insertionSort(int arr[], int n){
        for(int i =0;i<=n-1;i++){
            // for(int j =i;j<= n-1;j++){
            //     while(j>0 && arr[j-1]>arr[j]){
            //         int temp = arr[j-1];
            //         arr[j-1] = arr[j];
            //         arr[j] = temp;
            //     }
            // }
            int j=i;
            while(j>0 && arr[j-1]>arr[j]){
                int temp = arr[j-1];
                arr[j-1] = arr[j];
                arr[j] = temp;
                j--;
                System.out.println("Runs");
            }
        }
    }
    public static void main(String args[]){
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n  = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements  of the array:");
        for(int i = 0;i<n;i++){
            arr[i] = sc .nextInt();
        }
        insertionSort(arr, n);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
