import java.util.Scanner;
import java.util.Vector;

public class SubsequencesSumK {
    void printSubsequences(int index, Vector<Integer> vector, int s, int sum, int arr[], int n){
        if(index==n){
            if(s==sum){

                System.out.println(vector);
            }
            return;
        }
        // include the element at index
        vector.add(arr[index]);
        s += arr[index];
        printSubsequences(index+1, vector, s,sum,arr, n);
        s-= arr[index];
        
        // exclude the element at index
        vector.remove(vector.size()-1);
        printSubsequences(index+1, vector,s, sum, arr, n);
    }


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the numbers you want to enter in the array: ");
        int n = sc.nextInt();
        System.out.print("Enter the sum you want to find: ");
        int sum = sc.nextInt();
        System.out.println("The elements in the array are: ");
        int arr[] = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        SubsequencesSumK s = new SubsequencesSumK();
        Vector<Integer> vector = new Vector<>();
        // print all subsequences of the array
        s.printSubsequences(0,vector, 0, sum, arr,n);
    }
}
