import java.util.Scanner;
import java.util.Vector;

public class CountSubsequences {
    int printS(int ind, int s,int sum, int arr[],int n){
        if(ind==n){
            if(s==sum){
                return 1;
            }
            return 0;
        }
        // include the element at index
        s += arr[ind];
        int l = printS(ind+1, s,sum,arr,n);
        s -= arr[ind];
        // exclude the element at index
        int r = printS(ind+1, s,sum,arr,n);
        return l+r;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the numbers you want to enter in the array: ");
        int n = sc.nextInt();
        System.out.println("The elements in the array are: ");
        int arr[] = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the sum you want to find: ");
        int sum = sc.nextInt();
        CountSubsequences c = new CountSubsequences();
        
        // print count all subsequences of the array
        System.out.println("The count of all subsequences of the array is: "+c.printS(0, 0, sum, arr, n));
    }
}
