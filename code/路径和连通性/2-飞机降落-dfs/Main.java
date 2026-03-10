//https://www.luogu.com.cn/problem/P9241
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    // ==================================================================⬇️

 // 定义全局变量，方便在 dfs 函数中直接使用
    static int[] t;       // Ti: 飞机到达时刻
    static int[] d;       // Di: 可以盘旋的时间（即最晚开始降落时间为 Ti + Di）
    static int[] l;       // Li: 降落过程所需的时间
    static boolean[] v;   // Visited: 标记某架飞机是否已经降落
    static boolean rs = false; // Result: 标记当前这组数据是否找到了可行方案

    public static void main(String[] args) throws Exception {
        int z = fr.nextInt(); // 测试数据组数 T
        for (int i = 0; i < z; i++) {
            int n = fr.nextInt(); // 飞机总数 N
            t = new int[n];
            d = new int[n];
            l = new int[n];
            v = new boolean[n]; // 初始化，所有飞机设为未降落

            for (int j = 0; j < n; j++) {
                t[j] = fr.nextInt();
                d[j] = fr.nextInt();
                l[j] = fr.nextInt();
            }

            // 调用 DFS，初始状态：降落了0架飞机，跑道空闲时间为时刻0
            dfs(0, 0, n);

            // 输出结果并重置 rs 标记供下一组数据使用
            fw.println(rs ? "YES" : "NO");
            rs = false;
        }
        fw.close();
    }

    /**
     * @param count 已降落的飞机数量
     * @param ltime 上一架飞机降落完成的时间（即跑道空闲的时间）
     * @param n     总飞机数
     */
    public static void dfs(int count, int ltime, int n) {
        // 【最优性剪枝】如果已经找到了一种可行方案，直接返回，不再继续搜索
        if (rs) return;

        // 【递归出口】当所有飞机都成功降落
        if (count == n) {
            rs = true;
            return;
        }

        // 尝试在当前阶段让每一架还没降落的飞机尝试降落（全排列逻辑）
        for (int i = 0; i < n; i++) {
            if (!v[i]) { // 如果第 i 架飞机还没降落
                
                /* 【关键逻辑】计算第 i 架飞机实际开始降落的时间 stime：
                   1. 它不能早于到达时间 t[i]
                   2. 它不能早于跑道空闲时间 ltime（前一架降落完的时刻）
                */
                int stime = Math.max(t[i], ltime);

                /*
                   【判断条件】该飞机最晚必须在 t[i] + d[i] 时刻开始降落
                   如果算出的实际开始时间 stime 在允许范围内，则此路径可行
                */
                if (stime <= t[i] + d[i]) {
                    v[i] = true; // 【标记】
                    
                    // 递归：已降落数+1，该飞机的结束时间（stime + l[i]）作为下一架的起点参考点
                    dfs(count + 1, stime + l[i], n);
                    
                    v[i] = false; // 【回溯】撤销标记，以便尝试其他的飞机降落顺序
                }
            }
        }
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