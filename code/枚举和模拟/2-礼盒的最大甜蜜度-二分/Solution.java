//https://leetcode.cn/problems/maximum-tastiness-of-candy-basket/
import java.util.*;
public class Solution {
    /**
     * 目标：找到一个最大的“甜蜜度” d，使得能从数组中选出 k 个数，两两差值 >= d。
     * 本质：在甜蜜度的可能取值范围内进行二分搜索。
     */
    public int maximumTastiness(int[] price, int k) {
        // 1. 排序是贪心策略的前提。只有有序，才能通过单次遍历判断特定间距是否可行。
        Arrays.sort(price);

        // 2. 初始化二分搜索边界 [l, r)
        // l: 最小可能的甜蜜度（间距为 0）
        // r: 最大可能的甜蜜度（最大值与最小值的差）+ 1，遵循左闭右开习惯
        int l = 0, r = price[price.length - 1] - price[0] + 1;

        // 3. 执行二分搜索
        while (l < r) {
            // 计算中点，使用 l+(r-l)/2 防止 (l+r) 产生的整数加法溢出 (CSAPP 2.3.2)
            int m = l + (r - l) / 2;

            // 逻辑：如果间距 m 是可行的，说明我们可能还能挑战更大的间距
            if (isOk(price, k, m)) {
                l = m + 1; // 范围收缩至 [m + 1, r)，保留寻找更大值的可能
            } else {
                r = m;     // 间距太大不可行，范围收缩至 [l, m)
            }
        }

        // 4. 退出循环时 l 是第一个“不可行”的间距，所以 l-1 是最后一个“可行”的间距
        return --l;
    }

    /**
     * 校验函数：判断在给定的最小间距限制 v 下，能否选出至少 k 个数
     * 采用“贪心思想”：从左往右扫描，只要满足间距就立刻选上，这样能给后面留出更多空间。
     */
    boolean isOk(int[] arr, int k, int v) {
        // prev 初始化为足够小的数。注意：在 CSAPP 视角下，arr[i] - prev 若产生
        // 大正数减去大负数可能导致溢出。此处 Integer.MIN_VALUE / 2 是为了安全。
        int prev = Integer.MIN_VALUE / 2;
        int ct = 0; // 已选中的数字个数

        for (int i = 0; i < arr.length; i++) {
            // 如果当前数字与上一个选中数字的差值满足最小限制 v
            if (arr[i] - prev >= v) {
                ct++;           // 选中当前数字
                prev = arr[i];   // 更新上一个选中数字的记录
            }
        }
        
        // 如果能选出的数量 >= k，说明间距 v 是合法的
        return ct >= k;
    }
} {
    
}
