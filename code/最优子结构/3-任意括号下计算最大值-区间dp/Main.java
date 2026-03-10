//https://www.luogu.com.cn/problem/P1388
//空间复杂度小、更容易的解法见../../路径和连通性/...

import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    // ==================================================================⬇️

    static int n, k;
    static int[] a;

    public static void main(String[] args) throws Exception {
        // 数据读取
        n = fr.nextInt();
        k = fr.nextInt();
        a = new int[n];
        for (int i = 0; i < n; i++) a[i] = fr.nextInt();

        // 直接调用 DP 求解并输出
        System.out.println(solve());
    }

    public static long solve() {
        // dp[i][j][m] 表示在数字 a[i...j] 范围内，使用 m 个乘号所能获得的最大值
        long[][][] dp = new long[n][n][k + 1];

        // 1. 初始化：区间长度为 1（即数字本身），使用的乘号数为 0
        for (int i = 0; i < n; i++) {
            dp[i][i][0] = a[i];
        }

        // 2. 区间 DP：从小区间向大区间推导
        /*
        |——|——|——|——|——|——|——|——|——|——|
        0  1  2  3  4  5  6  7  8  9  10
              i-----p-----j--
        */
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1; // 当前区间右端点

                // 3. 尝试所有可能的切分点 p
                for (int p = i; p < j; p++) {
                    
                    // 4. 分配左右两边的乘号资源 (x 为左侧乘号数，y 为右侧乘号数)
                    for (int x = 0; x <= Math.min(k, p - i); x++) {
                        for (int y = 0; y <= Math.min(k - x, j - p - 1); y++) {
                            
                            // 逻辑 A：假设 p 处放置的是 '+'
                            // 总乘号数为 x + y，由左右两个子区间贡献
                            int mPlus = x + y;
                            if (mPlus <= k) {
                                long resPlus = dp[i][p][x] + dp[p + 1][j][y];
                                dp[i][j][mPlus] = Math.max(dp[i][j][mPlus], resPlus);
                            }

                            // 逻辑 B：假设 p 处放置的是 '×'
                            // 总乘号数为 x + y + 1，包括左右贡献及当前 p 处的乘号
                            int mMul = x + y + 1;
                            if (mMul <= k) {
                                long resMul = dp[i][p][x] * dp[p + 1][j][y];
                                dp[i][j][mMul] = Math.max(dp[i][j][mMul], resMul);
                            }
                        }
                    }   
                }
            }
        }
        // 返回最终状态：完整数组、使用 k 个乘号的最大值
        return dp[0][n - 1][k];
    }
    
    // ==================================================================⬆️

    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() throws Exception {
            while (st == null || !st.hasMoreTokens()) {
                String l = br.readLine();
                if (l == null)
                    return null;
                st = new StringTokenizer(l);
            }
            return st.nextToken();
        }

        String nextLine() throws Exception {
            st = null;
            return br.readLine();
        }

        int nextInt() throws Exception {
            return Integer.parseInt(next());
        }

        double nextDouble() throws Exception {
            return Double.parseDouble(next());
        }

        long nextLong() throws Exception {
            return Long.parseLong(next());
        }
    }

    static class FastWriter {
        BufferedWriter bw;

        FastWriter() {
            bw = new BufferedWriter(new OutputStreamWriter(System.out));
        }

        void print(Object o) throws Exception {
            bw.write(o.toString());
        }

        void println(Object o) throws Exception {
            bw.write(o.toString());
            bw.newLine();
        }

        void flush() throws Exception {
            bw.flush();
        }

        void close() throws Exception {
            bw.close();
        }
    }
}