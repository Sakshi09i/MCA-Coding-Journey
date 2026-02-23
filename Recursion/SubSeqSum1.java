import java.util.Scanner;
import java.util.Vector;

public class SubSeqSum1 {

    boolean printOneSubsequence(int index, Vector<Integer> vector, int s, int sum, int arr[], int n) {

        // Base Case
        if (index == n) {
            if (s == sum) {
                System.out.println("One subsequence is: " + vector);
                return true;   // Stop recursion
            }
            return false;
        }

        // Include current element
        vector.add(arr[index]);
        s += arr[index];

        if (printOneSubsequence(index + 1, vector, s, sum, arr, n))
            return true;

        // Backtrack
        s -= arr[index];
        vector.remove(vector.size() - 1);

        // Exclude current element
        if (printOneSubsequence(index + 1, vector, s, sum, arr, n))
            return true;

        return false;  // No valid subsequence found in this path
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.print("Enter the sum you want to find: ");
        int sum = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        SubSeqSum1 obj = new SubSeqSum1();
        Vector<Integer> vector = new Vector<>();

        boolean found = obj.printOneSubsequence(0, vector, 0, sum, arr, n);

        if (!found) {
            System.out.println("No subsequence found with given sum.");
        }
    }
}