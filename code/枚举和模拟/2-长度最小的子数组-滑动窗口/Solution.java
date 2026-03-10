//https://leetcode.cn/problems/minimum-size-subarray-sum/description/
//https://leetcode.cn/problems/minimum-size-subarray-sum/solution/biao-ti-xia-biao-zong-suan-cuo-qing-kan-k81nh/
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int le, r, l, rs, sum;
        rs = Integer.MAX_VALUE;
        le = nums.length;
        sum = r = l = 0;
        while (r < le) {
            sum += nums[r];
            while (sum - nums[l] >= target) {
                sum -= nums[l];
                l++;
            }
            if (sum >= target) {
                rs = Math.min(rs, r - l + 1);
            };
            r++;
        }
        return rs <= le ? rs : 0;
    }
}