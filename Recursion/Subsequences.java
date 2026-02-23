import java.util.*;
public class Subsequences {
    void printSubsequences(int index, Vector<Integer> vector, int arr[], int n){
        if(index==n){
            System.out.println(vector);
            return;
        }
        // include the element at index
        vector.add(arr[index]);
        printSubsequences(index+1, vector, arr, n);
        // exclude the element at index
        vector.remove(vector.size()-1);
        printSubsequences(index+1, vector, arr, n);
    }


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the numbers you want to enter in the array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        Subsequences s = new Subsequences();
        Vector<Integer> vector = new Vector<>();
        // print all subsequences of the array
        s.printSubsequences(0,vector, arr,n);
    }
}
