//https://leetcode.cn/problems/1fGaJU/?q=%E4%B8%A4%E6%95%B0%E4%B9%8B%E5%92%8C
//https://www.bilibili.com/video/BV1bP411c7oJ/?vd_source=33952b30ae6467330b98b47ef5fea60f

import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> rs = new ArrayList<>();
        int len = nums.length;
        for (int i = 0; i < len - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            if (nums[i] + nums[len - 1] + nums[len - 2] < 0) continue;
            if (nums[i] + nums[i + 1] + nums[i + 2] > 0) break;
            int lo = i + 1;
            int hi = len - 1;
            while (lo < hi) { 
                int sum = nums[i] + nums[lo] + nums[hi];
                if (sum == 0) {
                    rs.add(Arrays.asList(nums[i], nums[lo], nums[hi]));
                    while (lo + 1 < hi && nums[lo] == nums[lo + 1]) {
                        lo++;
                    }
                    while (hi - 1 > lo && nums[hi] == nums[hi - 1]) {
                        hi--;
                    }
                    lo++;
                    hi--;
                } else if (sum > 0) {
                    hi--;
                } else {
                    lo++;
                }
            }
        }
        return rs;
    }
}