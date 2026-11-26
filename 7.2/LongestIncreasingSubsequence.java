// скорость - O(n^2), память - O(n)
public class LongestIncreasingSubsequence {
    public static class Result {
        public int length;
        public int[] subsequence;
    }

    public static Result find(int[] arr) {
        int size = arr.length;
        int[] dp = new int[size];    // dp[i] - длина НВП, кончающейся на arr[i]
        int[] prev = new int[size];  // prev[i] - индекс предыдущего элемента
        int best = 0;                // конец самой длинной НВП

        for (int i = 0; i < size; i++) {
            dp[i] = 1;
            prev[i] = -1;
            for (int j = 0; j < i; j++) {
                // идем с конца в начало и ищем максимальную НВП
                if (arr[j] < arr[i] && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
            if (dp[i] > dp[best]) {
                best = i;
            }
        }

        int[] sub = new int[dp[best]];
        for (int i = best, k = sub.length - 1; k >= 0; k--) {
            sub[k] = arr[i];
            i = prev[i];
        }

        Result r = new Result();
        r.length = sub.length;
        r.subsequence = sub;
        return r;
    }
}
// i:      0   1   2   3   4   5   6   7   8   9
// arr:    7   1   4   3   3   5   4   8   6   9
// dp:     1   1   2   2   2   3   3   4   4   5
// prev:  -1  -1   1   1   1   2   2   5   5   7
// best = 9