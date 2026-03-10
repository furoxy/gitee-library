//https://leetcode.cn/problems/house-robber-ii/ 

class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        //对于编号i只有偷和不偷的情况
        //f(0):  
        //  max(if (tou[0]) {f(2)~f(n-2)?}
        //  ,else {f(1)~f(n-1)?})
        return Math.max(
            nums[0] + tou(nums, 2, n - 1),
            tou(nums, 1, n)
        );
    }

    static int tou(int[] nums, int s, int e) {
        //[s,e)
        int a, b;
        a = b = 0;
        for (int i = s; i < e; i++) {
            int c = Math.max(b, a + nums[i]);
            a = b;
            b = c;
        }
        return b;//b = c
    }
}