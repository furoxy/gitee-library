import java.util.*;

/**
 * 竞赛级索引最小堆 (IndexMinPQ)
 * 作用：支持 O(logN) 时间内的插入、删除最小值、以及“减小某个元素的值”
 */
class IndexHeap {
    static int[] pq;   // Heap Array: pq[k] 存储的是顶点的编号 (Index)
    static int[] qp;   // Inverse Index: qp[v] 存储顶点 v 在 pq 数组中的下标 (Position)
    static int[] dist; // Priority Value: dist[v] 存储顶点 v 对应的距离权重
    static int size;   // 当前堆中的元素个数

    /**
     * 初始化堆
     * @param n 顶点的最大编号
     */
    static void init(int n) {
        pq = new int[n + 1];
        qp = new int[n + 1];
        dist = new int[n + 1];
        // qp 初始化为 -1，表示所有顶点目前都不在堆中
        Arrays.fill(qp, -1);
        size = 0;
    }

    /**
     * 更新操作：如果顶点 v 不在堆中则插入；若已在堆中且新距离更短则更新 (decreaseKey)
     */
    static void update(int v, int d) {
        if (qp[v] == -1) { 
            // 1. 插入新顶点
            pq[++size] = v;    // 放在堆底
            qp[v] = size;      // 记录位置
            dist[v] = d;       // 设置权重
            swim(size);        // 上浮到正确位置
        } else if (d < dist[v]) { 
            // 2. 只有新距离 d 比旧距离更小时才更新 (符合 Dijkstra/Prim 逻辑)
            dist[v] = d;
            swim(qp[v]);       // 通过 qp[v] 瞬间定位到堆中的位置并上浮
        }
    }

    /**
     * 弹出并返回堆顶（权值最小）的顶点编号
     */
    static int poll() {
        int minV = pq[1];      // 堆顶元素（编号）
        swap(1, size--);       // 将堆顶与最后一个元素交换，size 减 1
        sink(1);               // 将新的堆顶下沉到正确位置
        qp[minV] = -1;         // 从堆中移除标志
        return minV;
    }

    /**
     * 上浮操作：保持最小堆性质（父节点比子节点小）
     * @param k 堆数组的下标
     */
    static void swim(int k) {
        // 当还没到根节点，且当前节点值比父节点 (k/2) 小时，交换
        while (k > 1 && dist[pq[k]] < dist[pq[k >> 1]]) {
            swap(k, k >> 1);
            k >>= 1;
        }
    }

    /**
     * 下沉操作：保持最小堆性质
     * @param k 堆数组的下标
     */
    static void sink(int k) {
        while ((k << 1) <= size) {
            int j = k << 1; // j 为左子节点 (2k)
            // 如果有右子节点 (2k+1) 且右子比左子更小，则选右子
            if (j < size && dist[pq[j + 1]] < dist[pq[j]]) j++;
            // 如果当前节点已经比最小的子节点还小，说明下沉到位了
            if (dist[pq[k]] <= dist[pq[j]]) break;
            swap(k, j);
            k = j;
        }
    }

    /**
     * 核心交换函数：不仅交换 pq 中的编号，必须同步更新 qp 索引
     */
    static void swap(int i, int j) {
        // 1. 交换 pq 数组：改变编号在堆中的位置
        int tmp = pq[i];
        pq[i] = pq[j];
        pq[j] = tmp;
        
        // 2. 更新 qp 数组：重新映射这些编号现在的堆位置
        // 注意：此时 pq[i] 已经是交换后的新编号了
        qp[pq[i]] = i;
        qp[pq[j]] = j;
    }
}