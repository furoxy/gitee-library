//https://leetcode.cn/problems/make-sum-divisible-by-p/description/

/*
定理一：给定正整数 x，y，z，p，如果 y mod p = x，那么 (y−z) mod p = 0 等价于 z mod p = x
定理二：给定正整数 x，y，z，p，那么 (y−z) mod p=x 等价于 z mod p = (y−x) mod p
*/
/*
起点为i终点为j的数组元素和可以是前缀和S_(i+1) - S(i)，长度为i - j + 1
*/
import java.util.*;

class Solution {
    public int minSubarray(int[] nums, int p) {
        int n = nums.length;
        
        // 1. 预处理前缀和数组
        // s[i] 表示前 i 个元素的和对 p 取模的结果
        // s[0] = 0 (处理从数组开头开始删除的情况)
        int[] s = new int[n + 1];
        for (int i = 0; i < n; i++) {
            s[i + 1] = (s[i] + nums[i]) % p;
        }

        // 2. 确定目标余数
        // x 是整个数组的余数。我们需要删除一个子数组，其和的余数也为 x。
        int x = s[n];
        if (x == 0) return 0; 

        int ans = n;
        // 使用 HashMap 记录每个余数最后出现的位置 (余数 -> 下标)
        // 这里的 (n + 1, 1) 是为了减少扩容开销，设置初始容量和负载因子
        Map<Integer, Integer> last = new HashMap<>(n + 1, 1);

        // 3. 线性扫描，利用哈希表寻找目标前缀和
        for (int i = 0; i <= n; i++) {
            // 将当前前缀和余数存入 map
            last.put(s[i], i);
            
            /**
             * 数学推导：
             * 我们要找一个 j < i，使得 (s[i] - s[j] + p) % p == x
             * 变形得：s[j] = (s[i] - x + p) % p
             */
            int target = (s[i] - x + p) % p;
            
            // 获取目标余数 target 最近一次出现的下标 j
            // 如果不存在，返回一个极小值 -n 以确保 i - j 不会更新最小长度
            int j = last.getOrDefault(target, Integer.MIN_VALUE);
            
            // 如果找到 target，计算子数组长度 i - j
            // 注意：此时被删除的是 nums[j...i-1] 这一段
            ans = Math.min(ans, i - j);
        }

        // 4. 判定结果
        // 如果 ans 仍然等于 n，说明删除整个数组才行（题目不允许）或无解
        return ans < n ? ans : -1;
    }
}