import java.util.*;
public class CheckPalindrome {
    public static void main(String arsg[]){
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n  = sc.nextInt();
        int rev = 0;
        int dup =n;
        while(n>0){
            int temp = n%10;
            n = n/10;
            rev = rev*10 + temp;;
        }

        if(dup == rev){
            System.out.println("Number is palindrome.");
        }
        else{
            System.out.println("Number is not a palindrome.");
        }
    }
}
