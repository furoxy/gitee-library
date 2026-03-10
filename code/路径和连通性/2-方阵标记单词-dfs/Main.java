//https://www.luogu.com.cn/problem/P1101  
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    //==================================================================⬇️
    
 // 1. 方向向量数组：定义了 8 个可能的直线移动方向（上、下、左、右、四个斜对角）
    static int[][] dr = {
        {-1, -1}, {-1, 0}, {-1, 1},
        { 0, -1},          { 0, 1},
        { 1, -1}, { 1, 0}, { 1, 1}
    };
    static char[][] g;        // 存储输入的字符方阵
    static boolean[][] marked; // 标记哪些字符属于完整的 "yizhong"
    static String key = "yizhong";

    public static void main(String[] args) throws Exception {
        int n = fr.nextInt();
        g = new char[n][n];
        marked = new boolean[n][n];

        // 读入方阵数据
        for (int i = 0; i < n; i++) {
            String line = fr.nextLine();
            for (int j = 0; j < n; j++) {
                g[i][j] = line.charAt(j);
            }
        }

        // 2. 遍历触发：遍历每一个格点，寻找单词的起点 'y'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 'y') {
                    // 3. 方向锁定：一旦发现 'y'，对 8 个方向分别启动独立的直线搜索
                    for (int[] d : dr) {
                        dfs(i, j, n, 0, d);
                    }
                }
            }
        }

        // 4. 格式化输出：根据标记数组决定输出原字符还是 '*'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (!marked[i][j]) { // 如果该点不属于任何完整的单词路径
                    fw.print("*");
                } else {
                    fw.print(g[i][j]);
                }
            }
            fw.print("\n");
        }
        fw.close();
    }
    
    /**
     * @param sx, sy  当前正在检查的格点坐标
     * @param lmt     方阵边界 (n)
     * @param tgt     当前匹配到 key ("yizhong") 的第几个索引
     * @param d       锁定的方向向量 (如 {-1, 0} 表示一直向上找)
     */
    static boolean dfs(int sx, int sy, int lmt, int tgt, int[] d) {
        // 5. 边界剪枝：越界 或 字符不匹配，直接返回 false（路径无效）
        if (sx >= lmt || sy >= lmt || sx < 0 || sy < 0 
                || g[sx][sy] != key.charAt(tgt)) {
            return false;
        }

        // 6. 递归出口：成功匹配到最后一个字符 'g' (tgt 为 6)
        if (tgt == key.length() - 1) {
            marked[sx][sy] = true; // 标记最后一个字母
            return true;
        }

        // 7. 直线推进：计算下一个坐标，方向向量 d 在递归链条中始终保持不变
        int nx = d[0] + sx;
        int ny = d[1] + sy;

        // 8. 结果回溯：如果后续的字符全部匹配成功（返回 true）
        if (dfs(nx, ny, lmt, tgt + 1, d)) {
            marked[sx][sy] = true; // 则在弹栈过程中，依次将路径上的坐标标记为有效
            return true;
        }

        return false; // 当前路径无法走完 "yizhong"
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