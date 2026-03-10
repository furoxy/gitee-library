import java.util.*;

public class BellmanFordDP {
    static class Edge {
        int u, v, weight;
        Edge(int u, int v, int w) { this.u = u; this.v = v; this.weight = w; }
    }

    public static void solve(int n, List<Edge> edges, int source) {
        // dp[k][i] 表示最多经过 k 条边到达 i 的最短距离
        long[][] dp = new long[n][n];
        
        // 初始化
        for (int k = 0; k < n; k++) {
            Arrays.fill(dp[k], Integer.MAX_VALUE);
        }
        dp[0][source] = 0;

        // DP 转移
        for (int k = 1; k < n; k++) {
            // 首先继承上一层的值
            System.arraycopy(dp[k - 1], 0, dp[k], 0, n);
            
            // 遍历所有边进行松弛
            for (Edge edge : edges) {
                if (dp[k - 1][edge.u] != Integer.MAX_VALUE) {
                    if (dp[k - 1][edge.u] + edge.weight < dp[k][edge.v]) {
                        dp[k][edge.v] = dp[k - 1][edge.u] + edge.weight;
                    }
                }
            }
        }

        // 负权环检测
        for (Edge edge : edges) {
            if (dp[n - 1][edge.u] != Integer.MAX_VALUE && 
                dp[n - 1][edge.u] + edge.weight < dp[n - 1][edge.v]) {
                System.out.println("图中存在负权环！");
                return;
            }
        }

        // 输出结果
        System.out.println("顶点\t最短距离");
        for (int i = 0; i < n; i++) {
            System.out.println(i + "\t" + (dp[n - 1][i] == Integer.MAX_VALUE ? "INF" : dp[n - 1][i]));
        }
    }

    public static void main(String[] args) {
        int n = 4; // A=0, B=1, C=2, D=3
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1, 6));
        edges.add(new Edge(0, 2, 5));
        edges.add(new Edge(1, 3, -1));
        edges.add(new Edge(2, 1, -2));
        edges.add(new Edge(2, 3, 4));

        solve(n, edges, 0);
    }
}