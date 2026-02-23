import java.util.Scanner;

public class NumberN_1Backtracking {
    void printNumber(int i,int n){
        if(i>1){
            return;
        }
        printNumber(i+1,n);
        System.out.println(i);
        
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print name n times: ");
        int n = sc.nextInt();
        NumberN_1Backtracking p = new NumberN_1Backtracking();
        p.printNumber(n,n);

    }
}
