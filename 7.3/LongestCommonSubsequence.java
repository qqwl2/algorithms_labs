// скорость и память = O(n * m)
public class LongestCommonSubsequence {
    public static int find(String x, String y) {
        int x_size = x.length();
        int y_size = y.length();
        int[][] dp = new int[x_size + 1][y_size + 1];
        // начинаем с 1, потому что в цикле всегда смотрим на предыдущее число
        for (int i = 1; i <= x_size; i++) {
            for (int j = 1; j <= y_size; j++) {
                if (x.charAt(i - 1) == y.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else if (dp[i - 1][j] > dp[i][j - 1]) {
                    dp[i][j] = dp[i - 1][j];
                } else {
                    dp[i][j] = dp[i][j - 1];
                }
            }
        }

        return dp[x_size][y_size];
    }
}
//         ""    D    C    D    A
//   ""   │ 0  │ 0  │ 0  │ 0  │ 0  │
//   A    │ 0  │ 0  │ 0  │ 0  │ 1  │
//   AB   │ 0  │ 0  │ 0  │ 0  │ 1  │
//   ABC  │ 0  │ 0  │ 1  │ 1  │ 1  │
//   ABCDE│ 0  │ 1  │ 1  │ 2  │ 2  │ 
//   ABCD │ 0  │ 1  │ 1  │ 2  │ 2  │