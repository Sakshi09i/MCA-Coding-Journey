import java.util.*;
public class Palindrome {

    boolean checkPalindrome(int i,String s){
        if(i>=s.length()/2){
            System.out.println("String is a palindrome");
            return true;
        }
        if(s.charAt(i)!=s.charAt(s.length()-i-1)){
            System.out.println("String is not a palindrome");
            return false;
        }
        return checkPalindrome(i+1,s);

    }

    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string to check a palindrome:");
        String s = sc.nextLine();
        Palindrome p = new Palindrome();
        p.checkPalindrome(0,s);

    }
}
