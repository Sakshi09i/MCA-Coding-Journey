import java.util.Scanner;
public class Factorial {
    int fact(int n){
        if(n==1 || n==0){
            return 1;
        }
        return n*fact(n-1);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number for factorial: ");
        int n = sc.nextInt();
        Factorial f = new Factorial();
        System.out.println("Factorial of "+ n+ " is :"+ f.fact(n)); 

    }
    
}
