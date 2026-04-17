import java.util.*;
class DP{

    static int[] dp;
    static int f(int n){
        if(n<=1){
            return n;
        }

        if(dp[n] != -1){
            return dp[n];
        }   
        return dp[n] = f(n-1)+f(n-2);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        dp = new int[n+1];
        Arrays.fill(dp,-1);

        System.out.println(f(n));



    }
}