// LeetCode 34. 在排序数组中查找元素的第一个和最后一个位置
// https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/
class Solution {
    
    /**
     * 方法一：左闭右开区间 [lo, hi) 
     * 核心逻辑：hi 初始化为 len，循环条件 lo < hi
     */
    public int[] searchRange1(int[] nums, int target) {
        int[] rs = new int[2];
        int len = nums.length;
        
        // 查找第一个 >= target 的位置
        rs[0] = start1(nums, target);
        
        // 边界检查：如果返回下标越界，或者该位置的值不是 target，说明 target 不存在
        if (rs[0] < 0 || rs[0] >= len || target != nums[rs[0]]) {
            rs[0] = rs[1] = -1;
        } else {
            // 巧妙转化：第一个 > target 的位置减去 1，就是最后一个 == target 的位置
            // 查找第一个 >= (target + 1) 的位置，再减 1
            rs[1] = start1(nums, target + 1) - 1;
        }
        return rs;
    }

    /**
     * 左闭右开 lowerBound 
     * 作用：返回第一个满足 nums[i] >= target 的索引 i
     */
    public int start1(int[] nums, int target) {
        int len = nums.length;
        int lo = 0;
        int hi = len; // 右端点不包含，初始化为数组长度
        
        while (lo < hi) { // 区间不为空时继续
            int mid = (hi - lo) / 2 + lo; // 防止溢出的向下取整
            if (nums[mid] >= target) {
                // 此时 mid 可能是答案，但也可能左边还有
                // 由于是右开区间，hi = mid 意味着排除了 mid 之后的所有数，但保留了 mid 作为一个边界
                hi = mid; 
            } else {
                // nums[mid] < target，mid 绝对不是答案
                // 由于是左闭区间，lo = mid + 1 明确跳过了被排除的 mid
                lo = mid + 1; 
            }
        }
        // 循环结束时 lo == hi，指向第一个满足 >= target 的位置
        return (lo == hi) ? lo : -1;
    }

    /**
     * 方法二：闭区间 [lo, hi]
     * 核心逻辑：hi 初始化为 len-1，循环条件 lo <= hi
     */
    public int[] searchRange2(int[] nums, int target) {
        int[] rs = new int[2];
        int len = nums.length;
        
        rs[0] = start2(nums, target);
        
        // 闭区间结束时，lo 指向第一个满足条件的元素
        if (rs[0] == len || nums[rs[0]] != target) {
            rs[0] = rs[1] = -1;
        } else {
            // 同样的逻辑，寻找下一个值的起点并回退一位
            rs[1] = start2(nums, target + 1) - 1;
        }
        return rs;
    }

    /**
     * 闭区间 lowerBound
     */
    public int start2(int[] nums, int target) {
        int lo, hi, len;
        len = nums.length;
        lo = 0;
        hi = len - 1; // 包含末尾元素
        
        while (lo <= hi) { // 只要区间还有一个元素就继续
            int mid = (hi - lo) / 2 + lo;
            if (nums[mid] < target) {
                // mid 太小，跳过 mid
                lo = mid + 1; 
            } else {
                // nums[mid] >= target，继续向左挤压以寻找第一个
                // 即使 nums[mid] == target，也要让 hi = mid - 1
                hi = mid - 1; 
            } 
        }
        // 循环结束时，hi < lo，且 lo = hi + 1
        // 此时 lo 刚好停在第一个满足 >= target 的位置上
        return lo;
    }
}