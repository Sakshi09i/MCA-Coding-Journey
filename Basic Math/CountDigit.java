import java.util.*;
public class CountDigit{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a numbers :");
        int n = sc.nextInt();
        int count = 0;
        while(n>0){
            int temp = n%10;
            n = n/10;
            count++;
        }
        System.out.println("Number of digits in the number is: " + count);
    }
}