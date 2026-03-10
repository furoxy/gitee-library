//https://www.luogu.com.cn/problem/P2040#ide
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    // ==================================================================⬇️

    // dr 数组存储相对于中心点的偏移量：下、上、右、左
    static int[][] dr = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    // rs 存储全局最小步数，初始化为最大值
    static int rs = Integer.MAX_VALUE;
    // g 存储 3x3 的灯阵状态，true 为亮，false 为灭
    static boolean[][] g = new boolean[3][3];

    public static void main(String[] args) throws Exception {
        // 初始化读取灯阵，转换为 boolean 矩阵
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                g[i][j] = (fr.next().equals("1"));
            }
        }
        
        // 从左上角坐标 (0, 0) 开始深度优先搜索，当前点击次数为 0
        dfs(0, 0, 0);
        
        // 输出最终找到的最小步数
        fw.println(rs);
        fw.close();
    }

    /**
     * DFS 函数：对每个格子进行“按”或“不按”的二选一决策
     * @param x 当前格子的行号
     * @param y 当前格子的列号
     * @param ct 走到当前状态累积的点击次数
     */
    public static void dfs(int x, int y, int ct) {
        // 1. 成功出口：检查当前灯阵是否全亮
        if (gotcha()) {
            rs = Math.min(ct, rs);
        }

        // 2. 终止条件与剪枝
        // ct >= rs: 剪枝，如果当前步数已超过已知最优解，没必要再往下搜
        // x >= 3: 越界判断，当行号达到 3 说明全部 9 个格子已决策完毕
        if (ct >= rs || x >= 3) {
            return;
        }

        // 3. 计算下一个决策格子的坐标（线性推进：从左到右，从上到下）
        // 如果当前列 y 是 2（最右侧），则下一格是下一行的第 0 列；否则行不变，列 +1
        int nx = (y == 2) ? x + 1 : x;
        int ny = (y + 1) % 3;

        // --- 决策路径 A：点击当前格子 (x, y) ---
        operate(x, y);           // 执行点击动作（改变自己和四周状态）
        dfs(nx, ny, ct + 1);      // 带着新状态进入下一层，次数 +1
        
        // --- 回溯过程 ---
        // 必须再次调用 operate，利用“按两次等于没按”的特性恢复灯阵现场
        // 这样在进入“决策路径 B”时，面对的灯阵状态才是干净的初始状态
        operate(x, y);

        // --- 决策路径 B：不点击当前格子 (x, y) ---
        dfs(nx, ny, ct);          // 直接进入下一层决策，次数不变
    }

    /**
     * 翻转函数：按下 (x, y) 位置的开关
     */
    public static void operate(int x, int y) {
        g[x][y] = !g[x][y];      // 改变中心点
        for (int[] d : dr) {     // 遍历四个方向
            int i = x + d[0];
            int j = y + d[1];
            // 越界检查，确保只翻转棋盘内的灯
            if (i >= 0 && j >= 0 && i < 3 && j < 3) {
                g[i][j] = !g[i][j];
            }
        }
    }

    /**
     * 检查函数：遍历整个矩阵检查是否所有灯都为 true (亮)
     */
    public static boolean gotcha() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (!g[i][j]) return false;
            }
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