import java.util.*;

public class ques02 {

    public static int minOperations(int[] A, int K) {
        int n = A.length;

       
        for (int i = 0; i < n; i++) {
            if ((A[i] - A[0]) % K != 0) {
                return -1;
            }
        }

        
        Arrays.sort(A);

       
        int target = A[n / 2];

        
        int operations = 0;
        for (int i = 0; i < n; i++) {
            operations += Math.abs(A[i] - target) / K;
        }

        return operations;
    }

    public static void main(String[] args) {
        int[] A = {2, 4, 6, 8, 10};
        int K = 2;

        System.out.println(minOperations(A, K)); 
    }
}