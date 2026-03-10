//https://leetcode.cn/problems/split-array-largest-sum/description/
class Solution {
    public int splitArray(int[] nums, int k) {
        int le = nums.length;
        long l = 0;
        long sum = 0;
        for (int i = 0; i < le; i++) {
            sum += nums[i];
            l = Math.max(l, nums[i]);
        }
        long r = sum + 1;
        while (l < r) {
            long m = (r - l) / 2 + l;
            if (isValid(nums, k, m)) {
                r = m;
            } else {
                l = m + 1;
            }
        }
        return (int)l;
    }

    boolean isValid(int[] nums, int k, long m) {
        int ct = 1;
        long sum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (sum + nums[i] > m) {
                ct++;
                sum = nums[i];
            } else {
                sum += nums[i];
            }
        }
        return ct <= k;
    }
}