//https://leetcode.cn/problems/minimum-time-to-complete-trips/description/
class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        int lo = Integer.MAX_VALUE;
        for (int i : time) {
            lo = Math.min(lo, i);
        }
        long l = (long) lo;
        long r = Long.MAX_VALUE;
        while (l < r) {
            long m = l + (r - l) / 2;
            if (isOk(time, totalTrips, m)) {
                r = m;
            } else {
                l = m + 1;
            }
        }
        return l;
    }

    boolean isOk(int[] arr, int ceiling, long v) {
        long sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += v / arr[i];
            if (sum >= ceiling) {
                return true;
            }
        }
        return false;
    }
}