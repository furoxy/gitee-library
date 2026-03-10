//https://leetcode.cn/problems/minimize-maximum-of-array/
class Solution {
    public int minimizeArrayValue(int[] nums) {
        int lo = 0;
        int hi = 0;
        for (int x : nums) hi = Math.max(hi, x);
        hi++;
        while (lo < hi) {
            int mi = lo + (hi - lo) / 2;
            if (isOk(nums, mi)) {
                hi = mi;
            } else {
                lo = mi + 1;
            }
        } 
        return lo;
    }

    boolean isOk(int[] nums, int v) {
        long extra = 0;
        for (int i = nums.length - 1; i >= 1; i--) {
            extra = Math.max(0, nums[i] + extra - v);
        }
        return nums[0] + extra <= v;
    } 
}