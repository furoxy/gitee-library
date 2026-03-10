//https://www.luogu.com.cn/problem/P8649
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    //==================================================================⬇️
    
    public static void main(String[] args) throws Exception {
        long rs = 0; // 改用 long 防止溢出
        int n = fr.nextInt();
        int k = fr.nextInt();
        
        // ct[i] 存储前缀和除以 k 余数为 i 的个数
        long[] ct = new long[k]; 
        
        // 重要：前缀和为 0 的初始状态（即什么都不选时和为 0，余数为 0）
        ct[0] = 1; 
        
        long currentSum = 0;
        for (int i = 0; i < n; i++) {
            currentSum += fr.nextInt();
            int remainder = (int)(currentSum % k);
            // 处理负数余数情况（虽然本题 ID 都是正数，但这是好习惯）
            remainder = (remainder + k) % k; 
            ct[remainder]++;
        }

        // 统计每一个余数出现的次数 n，从中选 2 个点即可构成一个 K 倍区间
        for (int i = 0; i < k; i++) {
            if (ct[i] >= 2) {
                // 组合公式：n * (n - 1) / 2
                rs += ct[i] * (ct[i] - 1) / 2;
            }
        }

        fw.println(rs);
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