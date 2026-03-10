//https://leetcode.cn/problems/repeated-string-match/description/
class Solution {
    public int repeatedStringMatch(String a, String b) {
        int al = a.length(); // 字符串a的长度
        int bl = b.length(); // 字符串b的长度
        
        // 关键：确定需要重复a的最小次数
        // 为什么是 bl/al + 2?
        // 1. bl/al：b至少需要这么多a才能包含b
        // 2. +2：考虑边界情况，比如a="abcd", b="cdabcdab"
        //    可能出现b跨越两个重复块的边界
        int n = bl / al + 2;
        
        // 构建足够长的重复字符串
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(a);
        }
        
        // 转换为字符数组便于KMP匹配
        char[] txt = sb.toString().toCharArray(); // 文本串（重复的a）
        char[] pat = b.toCharArray();            // 模式串（b）
        
        // 计算KMP算法的next数组（部分匹配表）
        int[] next = new int[bl];
        makeNext(b, next);
        
        // KMP字符串匹配
        int i;  // txt的索引
        int j = 0;  // pat的索引
        
        for (i = 0; i < txt.length; i++) {
            // 当字符不匹配时，根据next数组回退j
            while (j > 0 && txt[i] != pat[j]) {
                j = next[j - 1];
            }
            
            // 字符匹配，移动j指针
            if (txt[i] == pat[j]) j++;
            
            // 找到完整匹配
            if (j == bl) {
                // 计算需要重复a的次数
                // i/al + 1：因为i是从0开始的索引，需要加1
                // 例如：a长度=4，匹配结束在索引7，需要重复2次
                return (i / al + 1);
            }
        }
        
        // 未找到匹配
        return -1;
    }

    // 构建KMP算法的next数组
    // next[i]表示模式串前i+1个字符的最长相同前后缀长度
    public void makeNext(String pat, int[] next) {
        char[] ar = pat.toCharArray();
        next[0] = 0; // 第一个字符的前后缀长度为0
        
        int cur = 0; // 当前匹配的前缀长度
        
        for (int i = 1; i < ar.length; i++) {
            // 当字符不匹配时，回退到之前的位置
            while (cur > 0 && ar[i] != ar[cur]) {
                cur = next[cur - 1];
            }
            
            // 字符匹配，增加前缀长度
            if (ar[i] == ar[cur]) cur++;
            
            // 记录当前位置的最长前后缀长度
            next[i] = cur;
        }
    }
}