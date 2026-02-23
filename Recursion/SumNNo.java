import java.util.Scanner;
public class SumNNo {
    int sum(int n){
        if(n==0){
            return 0;
        }
        return n+sum(n-1);

    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print sum of n natural numbers: ");
        int n = sc.nextInt();
        SumNNo s = new SumNNo();
        int result = s.sum(n);
        System.out.println("Sum of n natural numbers is: " + result);
    }
}
