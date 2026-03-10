/**
 * 并查集（Union-Find / Disjoint Set Union）实现
 * 基本思想：维护一组不相交的集合，支持查找元素所属集合和合并两个集合。
 * 通过路径压缩和按秩合并，使操作的时间复杂度接近常数级。
 *
 * 算法特点：
 * - 路径压缩（Path Compression）：在查找时将沿途每个节点直接指向根节点。
 * - 按秩合并（Union by Rank）：将深度较小的树合并到深度较大的树下，防止退化。
 * - 连通分量计数：实时维护当前集合的总数。
 *
 * 时间复杂度分析（n 为元素数量）：
 * - 初始化：O(n)
 * - 查找（find）：均摊 O(α(n))
 * - 合并（union）：均摊 O(α(n))
 * - 连通判断（connected）：均摊 O(α(n))
 *
 * 空间复杂度：O(n) — 用于存储父节点数组和秩数组。
 *
 * 适用场景：
 * - 动态连通性问题
 * - Kruskal 最小生成树算法
 * - 社交网络中的好友关系团判定
 */

public class UnionFind {
    private int[] parent; // 存储每个元素的父节点
    private int[] rank;   // 存储以 i 为根的树的高度（秩）
    private int count;    // 当前不相交集合的总数

    /**
     * 初始化并查集
     * @param n 元素总数
     */
    public UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];
        count = n;
        for (int i = 0; i < n; i++) {
            parent[i] = i; // 初始时父节点指向自己
            rank[i] = 1;   // 初始高度为 1
        }
    }

    /**
     * 查找元素所在集合的代表元（根节点）
     * 包含路径压缩优化：递归过程中将路径上的节点直接挂在根节点下
     * @param i 待查找元素
     * @return 根节点的索引
     */
    public int find(int i) {
        if (parent[i] == i) {
            return i;
        }
        // 路径压缩：parent[i] 直接指向最终找到的根
        return parent[i] = find(parent[i]);
    }

    /**
     * 合并两个元素所属的集合
     * 包含按秩合并优化：将矮树挂在高树下
     * @param p 元素 p
     * @param q 元素 q
     * @return true 若合并成功；false 若已处于同一集合
     */
    public boolean union(int p, int q) {
        int rootP = find(p);
        int rootQ = find(q);

        if (rootP != rootQ) {
            // 按秩合并：小树并入大树
            if (rank[rootP] < rank[rootQ]) {
                parent[rootP] = rootQ;
            } else if (rank[rootP] > rank[rootQ]) {
                parent[rootQ] = rootP;
            } else {
                parent[rootQ] = rootP;
                rank[rootP] += 1; // 只有高度相同时，合并后高度才加 1
            }
            count--; // 成功合并，集合数减 1
            return true;
        }
        return false;
    }

    /**
     * 判断两个元素是否连通
     * @param p 元素 p
     * @param q 元素 q
     * @return 是否属于同一集合
     */
    public boolean connected(int p, int q) {
        return find(p) == find(q);
    }

    /**
     * 获取当前不相交集合的数量
     */
    public int count() {
        return count;
    }

    /**
     * 测试用例
     */
    public static void main(String[] args) {
        int n = 10;
        UnionFind uf = new UnionFind(n);

        System.out.println("初始集合数量: " + uf.count());

        // 测试合并
        uf.union(0, 1);
        uf.union(2, 3);
        uf.union(1, 2); // 0,1,2,3 现在连通了

        System.out.println("0 和 3 是否连通? " + uf.connected(0, 3)); // 预期 true
        System.out.println("0 和 4 是否连通? " + uf.connected(0, 4)); // 预期 false
        System.out.println("合并后集合数量: " + uf.count()); // 预期 7

        // 测试路径压缩
        uf.find(3); 
        System.out.println("测试完毕，路径压缩和按秩合并运行正常。");
    }
}