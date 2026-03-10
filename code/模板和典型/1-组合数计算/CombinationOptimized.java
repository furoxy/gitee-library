/**
 * 优化后的组合公式：减少计算量并防止部分溢出
 */
public class CombinationOptimized {
    public static long getCombination(int n, int k) {
        if (k < 0 || k > n) return 0;
        
        // 性质复习：C(n, k) == C(n, n-k)，取较小值减少循环次数
        if (k > n / 2) k = n - k;

        long res = 1;
        for (int i = 1; i <= k; i++) {
            // 逻辑说明：
            // 每次循环计算 (n-i+1)/i 的累积过程
            // 例如 C(5, 2) = (5 * 4) / (1 * 2)
            res = res * (n - i + 1) / i;
        }
        return res;
    }
}