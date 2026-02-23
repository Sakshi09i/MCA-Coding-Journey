import java.util.Scanner;
public class Pattern {
    void print1(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    void print2(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    void print3(int n){
        for(int i=1;i<n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    void print4(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i);
            }
            System.out.println();
        }
    }
    void print5(int n){
        for(int i=1;i<=n;i++){
            for(int j=0;j<n-i+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    void print6(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    void print7(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*i+1;j++){
                System.out.print("*");
            }
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    void print8(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*n-(2*i+1);j++){
                System.out.print("*");
            }
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    void print10(int n){
         for(int i=1;i<=2*n-1;i++){
            int stars =i;
            if(i>n){
                stars = 2*n-i;
            }
            for(int j=1;j<=stars;j++){
                System.out.print("*");
            }
            System.out.println();
         }
    }
    void print11(int n){
        int start = 1;
        for(int i=0;i<=n;i++){
            if(i%2==0){
                start = 1;
            }
            else{
                start=0;
            }
            for(int j=0;j<i;j++){
                System.out.print(start);
                start = 1 - start;
            }
            System.out.println();
        }
    }
    void print12(int n){
        int spaces = 2*n-1;
        for(int i=1;i<=n;i++){
            // numbers
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            // spaces
            for(int j=1;j<spaces;j++){
                System.out.print(" ");
            }
            // numbers
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }
            System.out.println();
            spaces -=2;
        }
    }
    void print13(int n){
        int num = 1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(num+" ");
                num++;
            }
            System.out.println();
        }
    }
    void print14(int n){
        for(int i=0;i<n;i++){
            // for(int j=0;j<=i;j++){
            //     System.out.print((char)('A'+j));
            // }
            for(char ch='A';ch<='A'+i;ch++){
                System.out.print(ch);
            }
            System.out.println();
        }
    }
    void print15(int n){
        for(int i=0;i<n;i++){
            for(char ch='A';ch<='A'+(n-i-1);ch++){
                System.out.print(ch);
            }
            System.out.println();
        }
    }
    void print16(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print((char)('A'+i));
            }
            System.out.println();
        }
    }
    void print17(int n){
        for(int i=0;i<n;i++){
            // spaces
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }

            // characters
            // char ch = 'A';
            // for(int j=0;j<2*i+1;j++){
            //     System.out.print(ch);
            //     if(j<i){
            //         ch++;
            //     }
            //     else{
            //         ch--;
            //     }
            // }

            char ch ='A';
            int breakpoint = (2*i+1)/2;
            for(int j=1;j<=2*i+1;j++){
                System.out.print(ch);
                if(j<=breakpoint){
                    ch++;
                }
                else{
                    ch--;
                }
            }

            // spaces
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    void print18(int n){
        for(int i=0;i<n;i++){
            for(char ch = (char)('E'-i);ch<='E';ch++){
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    void print19(int n){
        int iniS = 0;
        for(int i =0;i<n;i++){
            // stars
            for(int j = 1;j<=n-i;j++){
                System.out.print("*");
            }
            // spaces
            for(int j =0;j<iniS;j++){
                System.out.print(" ");
            }
            // stars
            for(int j = 1;j<=n-i;j++){
                System.out.print("*");
            }
            iniS +=2;
            System.out.println();
        }

        iniS = 2*n-2;
        for(int i =1;i<=n;i++){
            // stars
            for(int j = 1;j<=i;j++){
                System.out.print("*");
            }
            // spaces
            for(int j =0;j<iniS;j++){
                System.out.print(" ");
            }
            // stars
            for(int j = 1;j<=i;j++){
                System.out.print("*");
            }
            iniS -=2;
            System.out.println();
        }
    }
    void print20(int n){
        int spaces = 2*n - 2;
        for(int i=1;i<=2*n-1;i++){
            int stars =i;
            if(i>n){
                stars = 2*n-i;
            }
            // stars
            for(int j=1;j<=stars;j++){
                System.out.print("*");
            }
            // spaces
            // int spaces = 2*(n-stars);
            for(int j=1;j<=spaces;j++){
                System.out.print(" ");
            }
            // stars
            for(int j=1;j<=stars;j++){
                System.out.print("*");
            }
            System.out.println();

            if(i<n){
                spaces -=2;
            }
            else{
                spaces +=2;
            }
         }
    }
    void print21(int n){
        for(int i =0;i<n;i++){
            for(int j =0;j<n;j++){
                if( i==0 || j==0 || i==n-1 || j==n-1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");  
                }
            }
            System.out.println();
         }
    }
    void print22(int n){
        for(int i =0;i<2*n -1;i++){
            for(int j =0;j<2*n -1;j++){
                int top = i;
                int left = j;
                int right  = (2*n-2) - j;
                int down = (2*n-2) - i;
                // int min = Math.min(Math.min(top, down), Math.min(left, right));
                // System.out.print(n - min + " ");
                System.out.print(n-Math.min(Math.min(top,down),Math.min(left,right)));
            }
            System.out.println();
         }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the  number of test cases:");
        int t = sc.nextInt();

        Pattern p = new Pattern();
        for(int  i= 0;i<t;i++){
            System.out.println("Enter the values:");
            int n = sc.nextInt();
            // p.print1(n);
            // p.print2(n);
            // p.print3(n);
            // p.print4(n);
            // p.print5(n);
            // p.print6(n);
            // p.print7(n);
            // p.print8(n);
            // p.print10(n);
            // p.print11(n);
            // p.print12(n);
            // p.print13(n);
            // p.print14(n);
            // p.print15(n);
            // p.print16(n);
            // p.print17(n);
            // p.print18(n);
            // p.print19(n);
            // p.print20(n);
            // p.print21(n);
            p.print22(n);

        }
        sc.close();
    }
   
}



