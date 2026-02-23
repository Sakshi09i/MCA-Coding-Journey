import java.util.Scanner;

public class Number1_N {
    void printNumber(int i,int n){
        if(i>n){
            return;
        }
        System.out.println(i);
        printNumber(i+1,n);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print name n times: ");
        int n = sc.nextInt();
        Number1_N p = new Number1_N();
        p.printNumber(1,n);

    }
}
