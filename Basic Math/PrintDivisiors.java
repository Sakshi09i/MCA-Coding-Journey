import java.util.*;
public class PrintDivisiors {
    static Vector<Integer> v = new Vector<>();
    static void printDivisiors(int n){
        for(int i =1;i<=Math.sqrt(n);i++){
            if(n%i==0){
                v.add(i);
                if((n/i) != i){
                    v.add(n/i);
                } 
            }
        }
        Collections.sort(v);
        for(int it :v){
            System.out.print(it + " ");
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n  = sc.nextInt();
        printDivisiors(n);

        // System.out.println("Divisors of " + n + " are:");
        // for(int i =1;i<=Math.sqrt(n);i++){
        //     if(n%i ==0){
        //         System.out.println("The divisor of a given number is: "+ i);
        //     }
        //     if(i != n/i){
        //         System.out.println("The divisor of a given number is: "+ n/i);
        //     }
        // }
    }
}
