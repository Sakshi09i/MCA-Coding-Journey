import java.util.*;
public class NumberHashing {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        // precomputation
        Map<Integer,Integer> hash = new HashMap<>();
        for(int i =0;i<n;i++){
            if(hash.containsKey(arr[i])){
                hash.put(arr[i],hash.get(arr[i])+1);
            }else{
                hash.put(arr[i],1);
            }
        }

        int q = sc.nextInt();
        while(q-->0){
            int number = sc.nextInt();            

            if(hash.containsKey(number)){
                System.out.println(hash.get(number));
            }else{
                System.out.println(0);  
            }
        }
    }
}
