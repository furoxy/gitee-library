//https://www.luogu.com.cn/problem/B4158
//时间复杂度很低、n>15的解法见../../最优子结构/...

import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    // ==================================================================⬇️

    static int n;          // 数字的数量
    static int k;          // 规定必须使用的乘号数量
    static int rs;         // 存储最终的全局最大值
    static int[] a;        // 存储输入的 n个数字

    public static void main(String[] args) throws Exception {
        // 初始化最大值为最小整数，确保任何计算结果都能更新它
        rs = Integer.MIN_VALUE;

        n = fr.nextInt();
        k = fr.nextInt();
        a = new int[n];
        for (int i = 0; i < n; i++) {
    		a[i] = fr.nextInt();
    	}
        
        // 从第 0 个运算符位置开始搜索，初始加号用量 0，乘号用量 0
        dfs(0, 0, 0, new StringBuilder());
        fw.println(rs);
        fw.close();
    }

    /**
     * DFS 作用：递归枚举所有运算符的排列组合
     * @param id 当前正在决定第几个运算符（总共需要 n-1 个）
     * @param p  当前已使用的加号数量
     * @param m  当前已使用的乘号数量
     * @param sb 当前生成的运算符序列
     */
    public static void dfs(int id, int p, int m, StringBuilder sb) {
        // 递归出口：当所有 n-1 个运算符位置都决定好了
        if (id == n - 1) {
            // 只有当乘号数量正好等于要求的 k 时，才进行计算
            if (m == k) {
                // 更新全局最大值：通过改变括号位置计算当前序列的最大可能值
                rs = Math.max(rs, calc(sb));
            }
            return;
        }

        // 决策 1：尝试在该位置放置 '加号'
        // 限制条件：加号的总数不能超过 (总位置 n-1 减去 必须放的乘号数 k)
        if (p < (n - 1) - k) {
            sb.append('+');
            dfs(id + 1, p + 1, m, sb);
            sb.setLength(sb.length() - 1); // 回溯：撤销选择，返回上一层
        }

        // 决策 2：尝试在该位置放置 '乘号'
        // 限制条件：乘号的总数不能超过题目要求的 k
        if (m < k) {
            sb.append('×');
            dfs(id + 1, p, m + 1, sb);
            sb.setLength(sb.length() - 1); // 回溯
        }
    }

    /**
     * calc 作用：对于一种确定的运算符序列，通过区间 DP 找到加括号后的最大值
     * 核心逻辑：dp[i][j] = max( (a[i...k]) op (a[k+1...j]) )
     */
    public static int calc(StringBuilder sb) {
        // dp[i][j] 定义：数组 a 从下标 i 到下标 j 这一段数字，
        // 配合 sb 中对应的运算符，加括号后能得到的最大计算结果。
        int[][] dp = new int[n][n];

        // 1. 基础情况：区间长度为 1（只有一个数字）
        // 没有任何运算符，最大值就是数字本身
        for (int i = 0; i < n; i++) {
            dp[i][i] = a[i];
        }

        for (int range = 2; range <= n; range++) {
            // i 为区间的左端点
            for (int i = 0; i <= n - range; i++) {
                // j 为区间的右端点
                int j = i + range - 1;
                dp[i][j] = 0; 

                // 3. 枚举分割点 k：将区间 [i, j] 拆分为 [i, k] 和 [k+1, j]
                // 此时连接这两个子区间的运算符是 sb.charAt(k)
                for (int k = i; k < j; k++) {
                    char op = sb.charAt(k);
                    int leftValue = dp[i][k];      // 左半部分的最大值
                    int rightValue = dp[k + 1][j]; // 右半部分的最大值
                    
                    int currentRes;
                    if (op == '+') {
                        currentRes = leftValue + rightValue;
                    } else {
                        currentRes = leftValue * rightValue;
                    }
                    
                    // 只要当前分割方案的结果更大，就更新 dp[i][j]
                    dp[i][j] = Math.max(dp[i][j], currentRes);
                }
            }
        }

        // 返回从第一个数字到最后一个数字（整个表达式）的最大值
        return dp[0][n - 1];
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