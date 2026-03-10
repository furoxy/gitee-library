//https://www.luogu.com.cn/problem/B3693

//𝑆𝑖,𝑗 = 𝐴𝑖,𝑗 + 𝑆𝑖−1,𝑗 + 𝑆𝑖,𝑗−1 − 𝑆𝑖−1,𝑗−1
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();
    
    //==================================================================⬇️
    
    public static void main(String[] args) throws Exception {
        int t = fr.nextInt();
        while (t-- > 0) {
            int n = fr.nextInt();
            int m = fr.nextInt();
            int q = fr.nextInt();

            // 定义二维前缀和数组
            long[][] s = new long[n + 1][m + 1];

            // 1. 读入并预处理
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= m; j++) {
                	long val = Long.parseUnsignedLong(fr.next());
                    // 二维前缀和递推公式
                    s[i][j] = s[i - 1][j] + s[i][j - 1] - s[i - 1][j - 1] + val;
                }
            }

            // 2. 处理询问并计算异或和
            long xorSum = 0;
            for (int i = 0; i < q; i++) {
                int u = fr.nextInt();
                int v = fr.nextInt();
                int x = fr.nextInt();
                int y = fr.nextInt();

                // 二维区间和公式
                long currentAns = s[x][y] - s[u - 1][y] - s[x][v - 1] + s[u - 1][v - 1];
                
                // 按位异或和
                xorSum ^= currentAns;
            }
            
            // 输出无符号形式
            fw.println(Long.toUnsignedString(xorSum));
        }
        fw.close();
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