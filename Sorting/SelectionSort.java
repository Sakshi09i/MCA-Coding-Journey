import java.util.*;

public class SelectionSort{

    public static void selectionSort(int arr[], int n){
        // for(int i =0;i<=n-2;i++){
        //     int min = i;
        //     for(int j =i;j<= n-1;j++){
        //         if(arr[j]<arr[min]){
        //             min = j;
        //         }
        //     }
        //     int temp = arr[min];
        //     arr[min] = arr[i];
        //     arr[i] = temp;

        // }

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i; // Assume current index holds the minimum

            // Find the minimum element in the remaining array
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j; // Update minIndex if smaller is found
                }
            }
            // Swap the found minimum element with the first element of unsorted part
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }

        // Print the sorted array
        System.out.println("After selection sort:");
        for (int num : arr) {
            System.out.print(num + " ");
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
        selectionSort(arr, n);
        // System.out.println("Sorted array: " + Arrays.toString(arr));
    }
    
}