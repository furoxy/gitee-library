//https://leetcode.cn/problems/first-missing-positive/description/
/**
 * 题目：41. 缺失的第一个正数
 * 分类：模板和典型 -> 原地哈希 (Cyclic Sort)
 * 核心思想：利用数组下标 [0, n-1] 作为哈希槽位，尝试让数字 x 坐在下标 x-1 的位置上。
 * 复杂度：时间 O(n)，空间 O(1)
 */
public class FirstMissingPositive {
    public int firstMissingPositive(int[] nums) {
        int le = nums.length;
        if (le == 0) return 1;

        // 阶段一：原地哈希归位
        for (int i = 0; i < le; i++) {
            /**
             * 为什么用 while 而不是 if？
             * 因为从 nums[i]-1 处交换回来的新数字可能仍然在 [1, le] 范围内，
             * 我们需要继续将这个新数字送到它该去的地方，直到当前位置 i 
             * 坐着一个“无法归位”的数（负数、超大数或已重复的数）。
             */
            while (nums[i] > 0 && nums[i] <= le && nums[i] != nums[nums[i] - 1]) {
                // 将数字 nums[i] 交换到它理想的索引位置：nums[i] - 1
                swap(nums, i, nums[i] - 1);
            }
        }

        // 阶段二：线性扫描检阅
        for (int i = 0; i < le; i++) {
            // 如果下标 i 的位置没有坐着数字 i + 1，说明 i + 1 就是缺失的第一个正数
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        // 阶段三：收尾处理
        // 如果 1 到 le 全都各就各位了，那么缺失的必然是下一个正整数 le + 1
        return le + 1;
    }

    /**
     * 交换辅助函数：使用位运算（异或）实现原地交换
     * 注意：必须判断 i != j，否则同一位置异或会导致数值清零
     */
    public static void swap(int[] arr, int i, int j) {
        if (i == j) return;
        arr[i] = arr[i] ^ arr[j];
        arr[j] = arr[i] ^ arr[j];
        arr[i] = arr[i] ^ arr[j];
    }
}