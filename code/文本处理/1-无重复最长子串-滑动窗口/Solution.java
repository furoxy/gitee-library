//https://leetcode.cn/problems/longest-substring-without-repeating-characters/description/
import java.util.*;
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int le, rs, l, r;
        le = s.length();
        l = r = rs = 0;
        Map<Character, Integer> map = new HashMap<>();
        while (r < le) {
            char c = s.charAt(r);
            if (map.containsKey(c)) {
                //存在，当比l大时l来到get(c) + 1
                int end = map.get(c);
                if (l < end + 1) {
                    l = end + 1;
                }
            } 
            map.put(c, r);
            rs = Math.max(rs, r - l + 1);
            r++;
        }
        return rs;
    }
}