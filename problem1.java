import java.util.*;
public class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int n = s.length();
        String temp = s + s;
        int[] visited = new int[26];
        int left = 0, sum = 0, maxSum = 0;
        for (int right = 0; right < 2 * n; right++) {
            int ch = temp.charAt(right) - 'a';
            while (visited[ch] == 1 || (right - left + 1) > n) {
                int leftChar = temp.charAt(left) - 'a';
                visited[leftChar] = 0;
                sum -= (leftChar + 1);
                left++;
            }
            visited[ch] = 1;
            sum += (ch + 1);

            maxSum = Math.max(maxSum, sum);
        }

        System.out.println(maxSum);
    }
    return 0;
}
