import java.util.Arrays;

public class FloydWarshall {

    // 使用一个足够大但不会溢出的数值表示无穷大
    private static final int INF = 1000000000;

    /**
     * Floyd-Warshall 算法实现
     * @param n 顶点数量
     * @param graph 邻接矩阵表示的图，graph[i][j] 是边 i -> j 的权重
     */
    public static void runFloydWarshall(int n, int[][] graph) {
        // 1. 初始化距离矩阵 dist
        // 我们直接在原矩阵的副本上操作，代表 k=0 时的状态
        int[][] dist = new int[n][n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(graph[i], 0, dist[i], 0, n);
        }

        // 2. 核心三层循环
        // 外层 k 是当前允许作为“中转点”的最大顶点编号
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    // 状态转移方程：dist[i][j] = min(不经过k, 经过k)
                    // 只有当 i->k 和 k->j 都有路径时才尝试更新
                    if (dist[i][k] != INF && dist[k][j] != INF) {
                        if (dist[i][k] + dist[k][j] < dist[i][j]) {
                            dist[i][j] = dist[i][k] + dist[k][j];
                        }
                    }
                }
            }
        }

        // 3. 打印计算结果
        printMatrix(dist, n);
        
        // 4. 负权环检测
        // 如果对角线 dist[i][i] < 0，说明存在负权环
        for (int i = 0; i < n; i++) {
            if (dist[i][i] < 0) {
                System.out.println("\n警告：检测到图中存在负权环（点 " + i + " 在环中）。");
                return;
            }
        }
    }

    private static void printMatrix(int[][] dist, int n) {
        System.out.println("全源最短路径矩阵 (Floyd-Warshall):");
        System.out.print("      ");
        for (int i = 0; i < n; i++) System.out.printf("[%d]  ", i);
        System.out.println();
        
        for (int i = 0; i < n; i++) {
            System.out.printf("[%d] ", i);
            for (int j = 0; j < n; j++) {
                if (dist[i][j] == INF) {
                    System.out.print(" INF  ");
                } else {
                    System.out.printf("%4d  ", dist[i][j]);
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // 测试用例：4个顶点
        // 0 -> 1 (权重 3)
        // 0 -> 2 (权重 INF)
        // 0 -> 3 (权重 7)
        // 1 -> 0 (权重 8)
        // 1 -> 2 (权重 2)
        // 2 -> 0 (权重 5)
        // 2 -> 3 (权重 1)
        // 3 -> 0 (权重 2)
        int n = 4;
        int[][] testGraph = new int[n][n];

        // 初始化：对角线为0，其余为INF
        for (int[] row : testGraph) Arrays.fill(row, INF);
        for (int i = 0; i < n; i++) testGraph[i][i] = 0;

        // 填充边数据
        testGraph[0][1] = 3;
        testGraph[0][3] = 7;
        testGraph[1][0] = 8;
        testGraph[1][2] = 2;
        testGraph[2][0] = 5;
        testGraph[2][3] = 1;
        testGraph[3][0] = 2;

        runFloydWarshall(n, testGraph);
    }
}