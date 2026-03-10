/*
https://leetcode.cn/problems/search-in-rotated-sorted-array/description/
*/
class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        if (n == 0) return -1;
        
        // 1. 定位旋转点（最小值索引）
        int minId = findMin(nums);
        
        // 2. 判定 target 落在哪个单调坡上
        // target > nums[n-1] 说明它在左侧“高坡”，范围为 [0, minId)
        // 否则说明它在右侧“低坡”，范围为 [minId, n)
        if (target > nums[n - 1]) {
            return bs(nums, 0, minId, target);
        } else {
            return bs(nums, minId, n, target);
        }
    }

    /**
     * 寻找最小值的逻辑（本质是寻找第一个 <= 末尾元素的点）
     */
    int findMin(int[] arr) {
        int n = arr.length;
        int l = 0;
        int r = n - 1; // 这里的搜索空间是 [l, r]
        while (l < r) {
            int m = l + (r - l) / 2;
            // 以末尾元素为基准，判断 m 在高坡还是低坡
            if (arr[m] < arr[n - 1]) {
                r = m;     // m 在低坡，最小值可能是 m 或在 m 左侧
            } else {
                l = m + 1; // m 在高坡，最小值一定在 m 右侧
            }
        }
        return l;
    }

    /**
     * 标准左闭右开二分查找 [l, r)
     */
    int bs(int[] arr, int l, int r, int tgt) {
        int end = r;   // 记录传入的初始边界，用于后续越界检查
        int n = arr.length;
        
        while (l < r) {
            int m = l + (r - l) / 2;
            
            /* --- 重点复习：等号逻辑与收缩方向 ---
             * 目标：找到“第一个大于等于 tgt”的位置
             * * 1. 使用 >= tgt :
             * 如果 arr[m] == tgt，我们执行 r = m。
             * 这表示我们不立即返回，而是让右边界向左收缩，l 和 r 最终会锁定在
             * 满足条件的最左侧位置。
             * * 2. 如果不带等号 (arr[m] > tgt) :
             * 如果 arr[m] == tgt，会走 else 分支执行 l = m + 1。
             * 这会导致 l 直接跳过我们要找的 target，查找失败。
             */
            if (arr[m] >= tgt) {
                r = m;
            } else {                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          
                l = m + 1;
            }
        }

        /* --- 重点复习：出口检查的三重保险 ---
         * 1. l < n : 防止 target 极大时，l 累加到数组长度引发崩溃。
         * 2. l < end : 防止在左坡搜索时，l 越过 minId 跑到了右坡。
         * 3. arr[l] == tgt : 最终确认找到的是否为目标值。
         */
        if (l < n && l < end && arr[l] == tgt) {
            return l;
        }
        return -1;
    }
}