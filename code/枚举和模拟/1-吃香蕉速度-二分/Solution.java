//https://leetcode.cn/problems/koko-eating-bananas/description/
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int lo = 1;
        int hi = Integer.MAX_VALUE;
        while (lo < hi) {
            int mi = (hi - lo) / 2 + lo;
            if (isOk(piles, h, mi)) {
                hi = mi;
            } else {
                lo = mi + 1;
            }
        }
        return (lo == hi) ? lo : Integer.MAX_VALUE;
    }
    
    boolean isOk(int[] arr, int h, int mi) {
        int t = 0;
        for (int i = 0; i < arr.length; i++) {
            t += (mi - 1 + arr[i]) / mi;
        }
        return t <= h;
    }
}