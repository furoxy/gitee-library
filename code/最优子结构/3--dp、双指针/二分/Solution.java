import java.util.*;
//https://leetcode.cn/problems/maximum-total-damage-with-spell-casting/description/
class Solution {
    public long maximumTotalDamage(int[] power) {
        int n = power.length;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(power[i], map.getOrDefault(power[i], 0) + 1);
        }
        List<Integer> itg = new ArrayList<>();
        List<Long> sum = new ArrayList<>();
        for (int key : map.keySet()) {
            itg.add(key);
        }
        Collections.sort(itg);
        for (int i : itg) {
            sum.add((long) i * map.get(i));
        }
        return twoPointers(itg, sum, sum.size())
        == binaryST(itg, sum, sum.size()) ?
        binaryST(itg, sum, sum.size()) : -12345;
    }
    
    long binaryST(List<Integer> itg, List<Long> sum, int n) {
        long[] dp = new long[n + 1];
        for (int i = 0; i < n; i++) {
            int target = itg.get(i) - 3;
            int left = 0, right = i - 1, j = -1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (itg.get(mid) <= target) {
                    j = mid;
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            dp[i + 1] = Math.max(dp[i], sum.get(i) + (j != -1 ? dp[j + 1] : 0));
        }
        return dp[n];
    }
    
    long twoPointers(List<Integer> itg, List<Long> sum, int n) {
        long[] dp = new long[n + 1];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < i && itg.get(j) < itg.get(i) - 2) {
                j++;
            }
            dp[i + 1] = Math.max(dp[i], sum.get(i) + dp[j]);
        }
        return dp[n];
    }
}