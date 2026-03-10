//https://leetcode.cn/problems/merge-intervals/
import java.util.*;
// 题目：合并区间
// 思路：排序 + 贪心
// 核心思想：
// 1. 先按区间起点排序
// 2. 依次扫描，每次只与“已经合并好的最后一个区间”比较
// 3. 能合并就合并，不能合并就加入新段
class Solution {
    public int[][] merge(int[][] intervals) {

        // 区间个数
        int le = intervals.length;

        // 边界情况：没有区间
        if (le == 0) {
            return new int[][] {};
        }

        // 按区间起点从小到大排序
        // x[0] 表示区间的起点
        Arrays.sort(intervals, (int[] x, int[] y) -> (x[0] - y[0]));

        // 用来存放合并后的区间
        List<int[]> list = new ArrayList<>();

        // 遍历每一个区间
        for (int i = 0; i < le; i++) {

            // 如果结果列表为空，直接加入第一个区间
            if (list.isEmpty()) {
                list.add(intervals[i]);
            } else {

                // 当前区间起点
                int s = intervals[i][0];
                // 当前区间终点
                int e = intervals[i][1];

                // 已合并区间中最后一个区间的终点
                int last = list.get(list.size() - 1)[1];

                // 如果发生重叠：当前区间起点 <= 上一个区间终点
                if (last >= s) {
                    // 合并：更新最后一个区间的终点
                    // 取两个终点的最大值
                    list.get(list.size() - 1)[1] = Math.max(last, e);
                } else {
                    // 不重叠：说明是一个新的区间
                    list.add(intervals[i]);
                }
            }
        }

        // 将 List 转成二维数组返回
        return list.toArray(new int[list.size()][]);
    }
}
