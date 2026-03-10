//https://www.luogu.com.cn/problem/P2036#ide
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    //==================================================================⬇️

    static int n;
    static long[] s;
    static long[] b;
    static long minDiff = Long.MAX_VALUE;
    public static void main(String[] args) throws Exception {
        n = fr.nextInt();
        s = new long[n];
        b = new long[n];
        
        for (int i = 0; i < n; i++) {
            s[i] = fr.nextLong();
            b[i] = fr.nextLong();
        }
        
        // 从第 0 种食材开始，初始酸度为 1，初始苦度为 0，已选数量为 0
        dfs(0, 1, 0, 0);
        
        fw.println(minDiff);
        fw.close();
    }

    /**
     * @param index    当前处理的食材索引
     * @param currentS 当前累计酸度
     * @param currentB 当前累计苦度
     * @param count    已经选取的食材数量
     */
    static void dfs(int index, long currentS, long currentB, int count) {
        // 递归边界：处理完所有食材
        if (index == n) {
            // 必须至少选一种食材
            if (count > 0) {
                long diff = Math.abs(currentS - currentB);
                if (diff < minDiff) {
                    minDiff = diff;
                }
            }
            return;
        }

        // 决策 1：选择当前食材
        dfs(index + 1, currentS * s[index], currentB + b[index], count + 1);

        // 决策 2：不选当前食材
        dfs(index + 1, currentS, currentB, count);
    }
    
    // =================================================================⬆️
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