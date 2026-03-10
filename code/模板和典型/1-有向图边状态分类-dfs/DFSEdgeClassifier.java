import java.util.*;

public class DFSEdgeClassifier {
    // 节点状态：0-未访问, 1-访问中(在栈里), 2-已完全结束
    private static final int UNVISITED = 0;
    private static final int VISITING = 1;
    private static final int VISITED = 2;
    int treeEdges = 0, backEdges = 0, forwardEdges = 0, crossEdges = 0;

    private int[] status;
    private int[] pre;
    private int[] post;
    private int time = 0;
    private List<Integer>[] adj;

    public DFSEdgeClassifier(int n) {
        status = new int[n];
        pre = new int[n];
        post = new int[n];
        adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
    }

    public void addEdge(int u, int v) {
        adj[u].add(v);
    }

    public void dfs(int u) {
        pre[u] = ++time;
        status[u] = VISITING;

        for (int v : adj[u]) {
            System.out.print("探测边 (" + u + " -> " + v + "): ");
            
            if (status[v] == UNVISITED) {
                treeEdges++;
                System.out.println("【树边 Tree Edge】 - 发现新节点");
                dfs(v);
            } else if (status[v] == VISITING) {
                backEdges++;
                System.out.println("【回边 Back Edge】 - 检测到环！指向祖先");
            } else {
                // 此时 status[v] == VISITED，根据 pre 时间戳判定
                if (pre[u] < pre[v]) {
                    forwardEdges++;
                    System.out.println("【前向边 Forward Edge】 - 指向子孙的捷径");
                } else {
                    crossEdges++;
                    System.out.println("【横跨边 Cross Edge】 - 指向已处理完的其他分支");
                }
            }
        }

        post[u] = ++time;
        status[u] = VISITED;
    }

    public static void main(String[] args) {
        DFSEdgeClassifier graph = new DFSEdgeClassifier(4);
        // 构造一个包含所有边类型的典型图
        graph.addEdge(0, 1); // 树边
        graph.addEdge(1, 2); // 树边
        graph.addEdge(2, 0); // 回边 (形成环 0-1-2)
        graph.addEdge(0, 2); // 前向边 (0直接指向后裔2)
        graph.addEdge(3, 2); // 横跨边 (从新分支3指向已结束的分支2)

        System.out.println("开始从节点 0 DFS:");
        graph.dfs(0);
        System.out.println("\n开始从节点 3 DFS (处理剩余分支):");
        graph.dfs(3);
    }
}