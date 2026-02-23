import java.util.*;
public class ArmStrong {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int dup = n;
        int sum = 0;
        while(n>0){
            int temp = n%10;
            n = n/10;
            sum = sum+ (temp*temp*temp);
        }
        if(dup == sum){
            System.out.println("Number is armstrong.");
        }
        else{
            System.out.println("Number is not armstrong.");
        }
    }
}
