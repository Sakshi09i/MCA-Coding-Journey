import java.util.*;
public class Fibonacci {
    int printFibonacci(int n){
        // int a = 0, b = 1;
        // System.out.print("Fibonacci series: ");
        // for(int i=0; i<n; i++){
        //     System.out.print(a + " ");
        //     int c = a + b;
        //     a = b;
        //     b = c;
        // }
        if(n<=1){
            return n;
        }
        return printFibonacci(n-1) + printFibonacci(n-2);
    }
    public static void main(String args[]){
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter the number of terms in the Fibonacci series:");
        int n = sc.nextInt();
        Fibonacci f = new Fibonacci();
        System.out.println("Fibonacci series:");    
        f.printFibonacci(n);

    }
}
