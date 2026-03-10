/**
 * 背包问题动态规划解法
 * 包含：0-1背包（每个物品最多选一次）和完全背包（物品无限次可选）
 */
public class KnapsackDP {

    /**
     * 0-1背包问题：每种物品只有一个副本（要么选，要么不选）
     * 
     * @param weights  物品重量数组，weights[i]表示第i个物品的重量
     * @param values   物品价值数组，values[i]表示第i个物品的价值
     * @param capacity 背包总容量限制
     * @return 能装入背包的最大价值
     * 
     * 核心思想：
     * 1. dp[j] 表示容量为j的背包能获得的最大价值
     * 2. 对于每个物品i，有两种选择：
     *    - 不放入：dp[j] = dp[j] (保持原值)
     *    - 放入：dp[j] = dp[j - weight] + value
     * 3. 内层循环必须【逆序】，以确保每个物品只被计算一次
     *    原因：如果正序遍历，dp[j]会用到本轮更新过的dp[j-weight]，
     *          相当于物品被重复放入多次
     */
    public static int solve01Knapsack(int[] weights, int[] values, int capacity) {
        // 参数校验
        if (weights == null || values == null || 
            weights.length != values.length || capacity < 0) {
            return 0;
        }
        
        int n = weights.length;  // 物品数量
        // dp数组：dp[j]表示容量为j的背包能达到的最大价值
        // 数组大小为capacity+1，因为需要考虑容量0到capacity
        int[] dp = new int[capacity + 1];
        
        // 遍历所有物品
        for (int i = 0; i < n; i++) {
            int weight = weights[i];
            int value = values[i];
            
            // 【关键】逆序遍历容量：从最大容量到当前物品重量
            // j >= weight 保证背包能放下当前物品
            // 为什么逆序？
            // 假设正序遍历：j从小到大
            // dp[2] = max(dp[2], dp[0]+3) = 3 (放入物品i)
            // dp[4] = max(dp[4], dp[2]+3) = 6 (再次放入物品i，错误！)
            // 逆序遍历可以避免这种重复计算
            for (int j = capacity; j >= weight; j--) {
                // 状态转移方程：选择放入或不放入当前物品的较大值
                // dp[j]: 不放入当前物品，沿用上一轮的结果
                // dp[j - weight] + value: 放入当前物品，
                //   剩余容量j-weight的最优解 + 当前物品价值
                dp[j] = Math.max(dp[j], dp[j - weight] + value);
            }
            
            // 调试：打印每轮dp数组变化（可选）
            // System.out.println("处理物品" + i + "后: " + Arrays.toString(dp));
        }
        return dp[capacity];  // 最终结果：容量为capacity时的最大价值
    }

    /**
     * 完全背包问题：每种物品有无限个副本（可以选0个、1个、多个）
     * 
     * @param weights  物品重量数组
     * @param values   物品价值数组
     * @param capacity 背包总容量限制
     * @return 能装入背包的最大价值
     * 
     * 核心思想：
     * 1. dp[j] 表示容量为j的背包能获得的最大价值
     * 2. 对于每个物品i，可以放入0个、1个、2个...直到放不下
     * 3. 内层循环【正序】，允许在同一轮中多次累加同一个物品
     *    原因：dp[j]用到本轮更新过的dp[j-weight]，相当于可以重复放入
     */
    public static int solveCompleteKnapsack(int[] weights, int[] values, int capacity) {
        // 参数校验
        if (weights == null || values == null || 
            weights.length != values.length || capacity < 0) {
            return 0;
        }
        
        int n = weights.length;
        // dp数组：dp[j]表示容量为j的背包能达到的最大价值
        int[] dp = new int[capacity + 1];
        
        // 遍历所有物品
        for (int i = 0; i < n; i++) {
            int weight = weights[i];
            int value = values[i];
            
            // 【关键】正序遍历容量：从当前物品重量到最大容量
            // 为什么正序？
            // 假设物品重量2，价值3：
            // dp[2] = max(dp[2], dp[0]+3) = 3 (放入1个)
            // dp[4] = max(dp[4], dp[2]+3) = 6 (再放入1个，共2个)
            // dp[6] = max(dp[6], dp[4]+3) = 9 (再放入1个，共3个)
            // 实现了物品的多次选取
            for (int j = weight; j <= capacity; j++) {
                // 状态转移方程：考虑放入当前物品的可能性
                // 这里dp[j-weight]是已经更新过的，可能已经包含了当前物品
                dp[j] = Math.max(dp[j], dp[j - weight] + value);
            }
            
            // 调试：打印每轮dp数组变化（可选）
            // System.out.println("处理物品" + i + "后: " + Arrays.toString(dp));
        }
        return dp[capacity];
    }

    /**
     * 测试方法：对比0-1背包和完全背包的不同结果
     */
    public static void main(String[] args) {
        // 测试用例1：简单示例
        int[] weights = {2, 3, 4};
        int[] values = {3, 4, 5};
        int capacity = 5;
        
        System.out.println("=== 测试用例1 ===");
        System.out.println("物品重量: " + java.util.Arrays.toString(weights));
        System.out.println("物品价值: " + java.util.Arrays.toString(values));
        System.out.println("背包容量: " + capacity);
        
        // 0-1背包计算：
        // 容量5，可选组合：
        // - {2,3}：重量5，价值7 ← 最优
        // - {2}：重量2，价值3
        // - {3}：重量3，价值4
        // - {4}：重量4，价值5
        int result01 = solve01Knapsack(weights, values, capacity);
        System.out.println("0-1背包最大价值: " + result01 + " (预期: 7)");
        
        // 完全背包计算：
        // 容量5，可选组合：
        // - {2,2}：重量4，价值6
        // - {2,3}：重量5，价值7
        // 注意：这里完全背包的最优解是{2,3}=7，而不是{2,2}=6
        // 因为容量5时，能放下{2,3}组合
        int resultComplete = solveCompleteKnapsack(weights, values, capacity);
        System.out.println("完全背包最大价值: " + resultComplete + " (预期: 7)");
        
        System.out.println("\n=== 测试用例2：展示差异 ===");
        // 修改容量为6，展示两种背包的差异
        capacity = 6;
        System.out.println("背包容量: " + capacity);
        
        result01 = solve01Knapsack(weights, values, capacity);
        System.out.println("0-1背包最大价值: " + result01 + 
                         " (组合: {2,4}=8 或 {3,3}不存在，因为只有一个3)");
        
        resultComplete = solveCompleteKnapsack(weights, values, capacity);
        System.out.println("完全背包最大价值: " + resultComplete + 
                         " (组合: {2,2,2}=9，可以选3个重量2的物品)");
        
        // 验证两种背包的DP过程差异
        System.out.println("\n=== 内部DP过程对比 ===");
        System.out.println("0-1背包逆序遍历，每个物品只考虑一次");
        System.out.println("完全背包正序遍历，每个物品可考虑多次");
        
        // 打印DP表格的模拟
        System.out.println("\n模拟容量=6时，物品(2,3)的DP更新:");
        System.out.println("0-1背包（逆序）: 每个重量只放一次");
        System.out.println("完全背包（正序）: 可以重复放");
    }
    
    /**
     * 额外：二维DP版本的0-1背包（更容易理解，但空间效率低）
     * 用于对比学习
     */
    public static int solve01Knapsack2D(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        // dp[i][j]: 考虑前i个物品，容量为j时的最大价值
        // 需要+1是因为要考虑0个物品和容量0的情况
        int[][] dp = new int[n + 1][capacity + 1];
        
        for (int i = 1; i <= n; i++) {  // i从1开始，表示前i个物品
            int weight = weights[i - 1];  // 第i个物品的实际索引是i-1
            int value = values[i - 1];
            
            for (int j = 0; j <= capacity; j++) {
                if (j < weight) {
                    // 背包容量不够放第i个物品
                    dp[i][j] = dp[i - 1][j];  // 只能继承前i-1个物品的结果
                } else {
                    // 容量足够，可以选择放或不放
                    // 不放: dp[i-1][j] (继承之前的结果)
                    // 放: dp[i-1][j-weight] + value (腾出空间放当前物品)
                    dp[i][j] = Math.max(dp[i - 1][j], 
                                       dp[i - 1][j - weight] + value);
                }
            }
        }
        return dp[n][capacity];
    }
}