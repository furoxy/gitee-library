//https://leetcode.cn/problems/trapping-rain-water/description/
//https://leetcode.cn/problems/trapping-rain-water/solutions/1974340/zuo-liao-nbian-huan-bu-hui-yi-ge-shi-pin-ukwm/

class Solution {
    public int trapFOOL(int[] height) {
        int rs = 0;
        int len = height.length;
        int[] psum = new int[len];
        int[] ssum = new int[len];
        psum[0] = height[0];
        ssum[len - 1] = height[len - 1];
        for (int i = 1; i < len; i++) {
            psum[i] = Math.max(psum[i - 1], height[i]);
        }
        for (int i = len - 2; i >= 0; i--) {
            ssum[i] = Math.max(ssum[i + 1], height[i]);
        }
        for (int i = 0; i < len; i++) {
            int minH = Math.min(ssum[i], psum[i]);
            int rain = minH - height[i];
            if (rain > 0) {
                rs += rain;
            }
        }
        return rs;
    }

    public int trapWISE(int[] height) {
        int le = height.length;
        int rs = 0;
        int l = 0;
        int r = le - 1;
        int psmax = 0;
        int ssmax = 0;
        while (l <= r) {
            psmax = Math.max(psmax, height[l]);
            ssmax = Math.max(ssmax, height[r]);
            int rain;
            if (psmax >= ssmax) {
                rain = ssmax - height[r];
                r--;
            } else {
                rain = psmax - height[l];
                l++;
            }
            rs += rain;
        }
        return rs;
    }
}