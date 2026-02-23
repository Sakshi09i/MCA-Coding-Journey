import java.util.Scanner;

public class Number1_nBacktracking {
    void printNumber(int i,int n){
        if(i<1){
            return;
        }
        printNumber(i-1,n);
        System.out.println(i);
        
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print name n times: ");
        int n = sc.nextInt();
        Number1_nBacktracking p = new Number1_nBacktracking();
        p.printNumber(n,n);

    }
}
