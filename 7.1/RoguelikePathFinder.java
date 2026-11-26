// нашагиваем шаги по карте и считаем оптимальные суммы
// скорость и память = O(n * m)
public class RoguelikePathFinder {
    public static class Result {
        public int coins;
        public String path;
    }

    public static Result findPath(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dp = new int[n][m];
        String[][] path = new String[n][m];

        dp[0][0] = grid[0][0];
        path[0][0] = "";

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }
                if (i == 0) {
                    // верхняя строка: прийти можно только слева - шаг R
                    dp[i][j] = dp[i][j - 1] + grid[i][j];
                    path[i][j] = path[i][j - 1] + "R";
                } else if (j == 0) {
                    // левый столбец: прийти можно только сверху - шаг D
                    dp[i][j] = dp[i - 1][j] + grid[i][j];
                    path[i][j] = path[i - 1][j] + "D";
                } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                    // сверху сумма не меньше, чем слева - шаг D
                    // условие >=, а не > нужно для определенности. особого смысла нет
                    dp[i][j] = dp[i - 1][j] + grid[i][j];
                    path[i][j] = path[i - 1][j] + "D";
                } else {
                    // иначе - шаг 
                    dp[i][j] = dp[i][j - 1] + grid[i][j];
                    path[i][j] = path[i][j - 1] + "R";
                }
            }
        }
    
        Result result = new Result();
        result.coins = dp[n - 1][m - 1];
        result.path = path[n - 1][m - 1];
        return result;
    }
}
//         j=0   j=1   j=2   j=3 - grid
//  i=0 │   0     1     1     0
//  i=1 │   0     0     2     3
//  i=2 │   4    -2     1    -1
//  i=3 │  -3     8    -6     0

//           j=0   j=1   j=2   j=3 - dp
//  i=0 │    0     1     2     2
//  i=1 │    0     1     4     7
//  i=2 │    4     2     5     6
//  i=3 │    1    10     4     6 

//           j=0     j=1      j=2       j=3 - path
//  i=0 │   ""      "R"      "RR"      "RRR"
//  i=1 │   "D"     "RD"     "RRD"     "RRDR"
//  i=2 │   "DD"    "DDR"    "RRDD"    "RRDRD"
//  i=3 │   "DDD"   "DDRD"   "DDRDR"   "RRDRDD"