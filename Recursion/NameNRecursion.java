import java.util.*;
public class NameNRecursion{
    void printName(int i,int n){
        if(i>n){
            return;
        }
        System.out.println("Sakshi");
        printName(i+1,n);
    }
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print name n times: ");
        int n = sc.nextInt();
        NameNRecursion p = new NameNRecursion();
        p.printName(1,n);

    }
}