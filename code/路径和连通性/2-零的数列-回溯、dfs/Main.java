//https://www.luogu.com.cn/problem/P1473
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    // ==================================================================⬇️

    public static void main(String[] args) throws Exception {
    	int n = fr.nextInt();
    	dfs(1, n, 0, 1, new StringBuilder("1"));
    	fw.close();
    }
    
    public static void dfs(int s, int n, int sum, int last, StringBuilder sb) throws Exception {
        if (s == n) {
            if (sum + last == 0) fw.println(sb.toString());
            return;
        }

        int next = s + 1;
        int len = sb.length();

        // 1. 空格 (ASCII 32)
        // 如果之前是 -2, 现在是 3, 那么 -2 变成 -23
        int nextLast = (last > 0) ? last * 10 + next : last * 10 - next;
        dfs(next, n, sum, nextLast, sb.append(" ").append(next));
        sb.setLength(len);

        // 2. 加号 (ASCII 43)
        // 之前的 last 终于可以结算进 sum 了
        dfs(next, n, sum + last, next, sb.append("+").append(next));
        sb.setLength(len);

        // 3. 减号 (ASCII 45)
        // 之前的 last 结算进 sum，新的块是 -next
        dfs(next, n, sum + last, -next, sb.append("-").append(next));
        sb.setLength(len);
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