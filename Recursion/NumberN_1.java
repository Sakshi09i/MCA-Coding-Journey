import java.util.Scanner;

public class NumberN_1 {
    void printNumber(int i,int n){
        if(i<n){
            return;
        }
        System.out.println(i);
        printNumber(i-1,n);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print name n times: ");
        int n = sc.nextInt();
        NumberN_1 p = new NumberN_1();
        p.printNumber(n,n);

    }
}
