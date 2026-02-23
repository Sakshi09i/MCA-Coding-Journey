import java.util.Scanner;
public class Reverse {

    void reverse(int i,int n,int arr[]){
        if(i>=n/2){
            return;
        }
        int temp = arr[i];
        arr[i] = arr[n - i - 1];
        arr[n - i - 1] = temp;
        reverse(i+1,n,arr);
    }
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number in array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements in array:");
        for(int i = 0;i<n;i++){
            arr[i]= sc.nextInt();
        }
        Reverse r = new Reverse();
        r.reverse(0,n,arr);
        for(int i = 0;i<n;i++){
            System.out.println(arr[i]);
        }

    }
}
