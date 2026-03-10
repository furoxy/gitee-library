//https://leetcode.cn/problems/container-with-most-water/description/
//https://leetcode.cn/problems/container-with-most-water/solutions/1974355/by-endlesscheng-f0xz
class Solution {
    public int maxArea(int[] height) {
        int rs = 0;
        int n = height.length;
        int l = 0;
        int r = n - 1;
        while (l < r) {
            rs = Math.max(rs, Math.min(height[r], height[l]) * (r - l));
            if (height[l] >= height[r]) {
                r--;
            } else {
                l++;
            }
        }
        return rs;
    }
}