//https://leetcode.cn/problems/minimum-window-substring/description/
import java.util.*;
class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> tm = new HashMap<>();
        Map<Character, Integer> sm = new HashMap<>();

        // 只统计 t 中需要的字符，不需要预先填充所有字母
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            tm.put(c, tm.getOrDefault(c, 0) + 1);
        }

        int l = 0;
        int ct = 0; // 当前窗口已匹配的 t 字符总数（不超出需求）
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int r = 0; r < s.length(); r++) {
            char rc = s.charAt(r);
            sm.put(rc, sm.getOrDefault(rc, 0) + 1);

            // 只有当 rc 是 t 中需要的字符，且当前数量不超过需求时，才增加 ct
            if (tm.containsKey(rc) && sm.get(rc) <= tm.get(rc)) {
                ct++;
            }

            // 当窗口完全覆盖 t 时，尝试收缩左边界
            while (ct == t.length()) {
                // 更新最小窗口
                if (r - l + 1 < minLen) {
                    minLen = r - l + 1;
                    start = l;
                }

                char lc = s.charAt(l);
                sm.put(lc, sm.get(lc) - 1);

                // 如果移除后导致该字符不再满足需求，则 ct 减少
                if (tm.containsKey(lc) && sm.get(lc) < tm.get(lc)) {
                    ct--;
                }
                l++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}