//https://leetcode.cn/problems/delete-and-earn/
/*
根据题意，在选择了元素 x 后，该元素以及所有等于 x−1 或 x+1 的元素会从数组中删去。
若还有多个值为 x 的元素，由于所有等于 x−1 或 x+1 的元素已经被删除，我们可以直接删除 x 并获得其点数。
因此若选择了 x，所有等于 x 的元素也应一同被选择，以尽可能多地获得点数。
*/
class Solution {
    public int deleteAndEarn(int[] nums) {
        int maxV = 0;
        for (int v : nums) {
            maxV = Math.max(maxV, v);
        }
        int[] sum = new int[maxV + 1];
        for (int v : nums) {
            sum[v] += v;
        }
        return f(sum);
    }
    public static int f(int[] arr) {
        int le = arr.length;
        int a = arr[0];
        int b = Math.max(arr[0], arr[1]);
        for (int i = 2; i < le; i++) {
            int tmp = b;
            b = Math.max(a + arr[i], b);
            a = tmp;
        }
        return b;
    }
}