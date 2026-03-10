//https://leetcode.cn/problems/count-pairs-whose-sum-is-less-than-target/
//https://leetcode.cn/problems/count-pairs-whose-sum-is-less-than-target/solutions/2396216/onlogn-pai-xu-shuang-zhi-zhen-by-endless-qk40
import java.util.*;
class Solution {
    public int countPairs(List<Integer> nums, int target) {
        Collections.sort(nums);
        int rs = 0;
        int l = 0;
        int r = nums.size() - 1;
        while (l < r) {
            if (nums.get(l) + nums.get(r) < target) {
                rs += r - l;
                l++;
            } else {
                r--;
            }
        }
        return rs;
    }
}