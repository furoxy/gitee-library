//https://leetcode.cn/problems/maximum-running-time-of-n-computers

class Solution {
    public long maxRunTime(int n, int[] batteries) {
        int le = batteries.length;
        long l = 1;
        long sum = 0;
        for (int i = 0; i < le; i++) {
            sum += batteries[i];
        }
        long r = sum + 1;
        while (l < r) {
            long m = l + (r - l) / 2;
            if (isValid(batteries, n, m)) {
                l = m + 1;
            } else {
                r = m;
            }
        }
        return l - 1;
    }

    boolean isValid(int[] arr, int n, long v) {
        long fragment = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= v) {
                if (--n <= 0) return true; 
            } else {
                fragment += arr[i];
            }
        }
        return fragment >= n * v;
    }
}