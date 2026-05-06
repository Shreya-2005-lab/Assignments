import java.util.HashSet;

public class ques01 {

    public static int maxCyclicSum(String S) {
        int n = S.length();
        String T = S + S; 
        
        HashSet<Character> set = new HashSet<>();
        
        int left = 0;
        int currentSum = 0;
        int maxSum = 0;

        for (int right = 0; right < T.length(); right++) {
            char ch = T.charAt(right);
            int val = ch - 'a' + 1;

           
            while (set.contains(ch) || (right - left + 1) > n) {
                char leftChar = T.charAt(left);
                set.remove(leftChar);
                currentSum -= (leftChar - 'a' + 1);
                left++;
            }

            
            set.add(ch);
            currentSum += val;

            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        String S = "abca";
        System.out.println(maxCyclicSum(S)); 
    }
}