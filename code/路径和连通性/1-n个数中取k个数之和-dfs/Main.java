//https://www.luogu.com.cn/problem/P1036
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    // ==================================================================⬇️

    static int n;
    static int k;
    static long[] x;
    static int rs;
    public static void main(String[] args) throws Exception {
        n = fr.nextInt();
        k = fr.nextInt();
        x = new long[n];
        for (int i = 0; i < n; i++) {
            x[i] = fr.nextLong();
        }
        dfs(0, 0, 0);
        fw.println(rs);
        fw.close();
    }

    public static void dfs(int id, int ct, long sum) {
        if (ct == k) {
            if (isValid(sum)) {
                rs++;
            }
            return;
        }
        if (id >= n) {
            return;
        }
        for (int i = id; i < n; i++) {
            dfs(i + 1, ct + 1, sum + x[i]);
        }
    }

    public static boolean isValid(long num) {
        if (num < 2) return false;
        if (num == 2 || num == 3) return true;
        if (num % 2 == 0 || num % 3 == 0) return false;
        for (int i = 5; (long)i * i <= num; i += 6) {
            if (num % i == 0 || num % (i + 2) == 0) 
                return false;
        }
        return true;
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