//https://leetcode.cn/problems/count-the-number-of-fair-pairs/description/
import java.util.*;
class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        int le = nums.length;
        long rs = 0;
        for (int i = 0; i < le; i++) {
            // 目标：lower−nums[j]≤nums[i]≤upper−nums[j]

            // 找到 >upper−nums[j] 的第一个数，设其下标为 r，
            // 那么下标在 [0,r−1] 中的数都是 ≤upper−nums[j] 的，这有 r 个。
            // 如果 [0,j−1] 中没有找到这样的数，那么二分结果为 j。
            // 这意味着 [0,j−1] 中的数都是 ≤upper−nums[j] 的，这有 j 个。
            int hi = bsl(nums, i, upper - nums[i] + 1);
            // 找到 ≥lower−nums[j] 的第一个数，设其下标为 l，
            // 那么下标在 [0,l−1] 中的数都是 <lower−nums[j] 的，这有 l 个。
            // 如果 [0,j−1] 中没有找到这样的数，那么二分结果为 j。
            // 这意味着 [0,j−1] 中的数都是 <lower−nums[j] 的，这有 j 个。
            int lo = bsl(nums, i, lower - nums[i]);
            // 满足 lower−nums[j]≤nums[i]≤upper−nums[j] 的 nums[i] 的个数为 r−l，加入答案。
            rs += hi - lo;
        }
        return rs;
    }

    int bsl(int[] nums, int hi, int tgt) {
        int lo = 0;
        while (lo < hi) {
            int mi = lo + (hi - lo) / 2;
            if (nums[mi] >= tgt) {
                hi = mi;
            } else {
                lo = mi + 1;
            }
        }
        return hi;
    }
}