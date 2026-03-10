public class EditDistance {

    /**
     * 计算两个字符串之间的编辑距离
     * @param word1 源字符串
     * @param word2 目标字符串
     * @return 最小编辑步数
     */
    public static int calculateDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        // dp[i][j] 表示 word1 前 i 个字符转换为 word2 前 j 个字符所需的最小操作数
        int[][] dp = new int[m + 1][n + 1];

        // 初始化：从长度为 i 的字符串转换为空字符串，需要 i 次删除操作
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }

        // 初始化：从空字符串转换为长度为 j 的字符串，需要 j 次插入操作
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        // 填充矩阵
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    // 字符相同，不需要额外操作
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // 字符不同，取三种操作的最小值并加 1
                    // 1. dp[i - 1][j] + 1 : 删除 (Delete)
                    // 2. dp[i][j - 1] + 1 : 插入 (Insert)
                    // 3. dp[i - 1][j - 1] + 1 : 替换 (Replace)
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], 
                                   Math.min(dp[i - 1][j], dp[i][j - 1]));
                }
            }
        }

        return dp[m][n];
    }

    public static void main(String[] args) {
        String s1 = "intention";
        String s2 = "execution";
        
        int distance = calculateDistance(s1, s2);
        System.out.println("字符串 \"" + s1 + "\" 与 \"" + s2 + "\" 的编辑距离为: " + distance);
    }
}