//https://www.luogu.com.cn/problem/CF816B#ide
// 差分数组的前缀和是原数组
// 如果差分数组被修改，再求一次前缀和就能得到原数组
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    //==================================================================⬇️
    
    public static void main(String[] args) throws Exception {
        // 1. 读取输入
        int n = fr.nextInt(); // 配方数
        int k = fr.nextInt(); // 阈值
        int q = fr.nextInt(); // 询问数

        // 数组大小开到 200005，因为温度最大 20000
        int[] diff = new int[200005];  // 差分数组：存“旗子”
        int[] count = new int[200005]; // 计数数组：存每个温度被推荐了多少次
        int[] sum = new int[200005];   // 前缀和数组：存“前 i 个温度里合格的个数”

        // 2. 【差分操作】
        // 处理 n 个配方，不需要用循环去涂色，只需标记起点和终点的后一个
        for (int i = 0; i < n; i++) {
            int l = fr.nextInt();
            int r = fr.nextInt();
            diff[l]++;     // 起点：开始增加
            diff[r + 1]--; // 终点的后一个：结束增加
        }

        // 3. 【还原操作】
        // 拿着旗子从左往右走，累加出每个温度真实的推荐次数
        int current = 0;
        for (int i = 1; i <= 200000; i++) {
            current += diff[i]; // 累加当前的旗子
            count[i] = current;         // 得到温度 i 被推荐的真实次数
        }

        // 4. 【统计合格温度】
        // 看看哪些温度 >= k，并把它们转化成前缀和，方便 $O(1)$ 查询
        for (int i = 1; i <= 200000; i++) {
            int isOk = 0;
            if (count[i] >= k) {
                isOk = 1; // 这个温度合格
            }
            // sum[i] 表示从温度 1 到 i 共有多少个合格的温度
            sum[i] = sum[i - 1] + isOk;
        }

        // 5. 【查询操作】
        // 处理 q 个询问，每次直接相减
        for (int i = 0; i < q; i++) {
            int a = fr.nextInt();
            int b = fr.nextInt();
            // 1 到 b 的合格数 减去 1 到 a-1 的合格数
            fw.println(sum[b] - sum[a - 1]);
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