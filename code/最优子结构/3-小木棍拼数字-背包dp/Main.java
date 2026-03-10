import java.io.*;
import java.util.*;

public class Main {
	static FastReader fr = new FastReader();
	static FastWriter fw = new FastWriter();

	// ==================================================================⬇️

	// 最大火柴数
	static int maxN = 100000;

	// 每个数字 0~9 需要的火柴数（七段数码管模型）
	static int[] need  = {6, 2, 5, 5, 4, 5, 6, 3, 7, 6};

	// minLen[i] = 用 i 根火柴能拼出的“最少位数”
	static int[] minLen = new int[100005];

	// bestDigit[i] = 在达到 minLen[i] 的情况下，
	// 最后一次选择的数字（用于理解转移来源，非必须）
	static int[] bestDigit = new int[100005];

	// 是否已经预处理
	static boolean isPrepared = false;

	public static void main(String[] args) throws Exception {
	    int T = fr.nextInt();
	    for (int i = 0; i < T; i++) {
	        int n = fr.nextInt();
	        solve(n);
	    }
	    fw.close();
	}


	/*
	 * 预处理函数
	 *
	 * 目标：
	 * 计算所有 0 ~ 100000 火柴数情况下的最小位数
	 *
	 * 状态定义：
	 * minLen[i] = 用 i 根火柴能组成的最小数字位数
	 *
	 * 这是一个“完全背包”：
	 * 每个数字可以无限使用
	 */
	static void prepare() {

	    // 初始化为极大值（表示不可达）
	    Arrays.fill(minLen, 1000000);

	    // 0 根火柴 -> 0 位数
	    minLen[0] = 0;

	    // 从小到大枚举火柴数
	    for (int i = 2; i <= 100000; i++) {

	        // 枚举最后一位放什么数字
	        for (int d = 0; d <= 9; d++) {

	            int c = need[d];   // 该数字所需火柴数

	            if (i >= c) {

	                // 如果前一个状态可达
	                if (minLen[i - c] + 1 < minLen[i]) {

	                    // 更新更小位数
	                    minLen[i] = minLen[i - c] + 1;

	                    // 记录当前最佳数字（仅用于理解）
	                    bestDigit[i] = d;
	                }
	                // 位数相同，选更小数字（保证字典序更小）
	                else if (minLen[i - c] + 1 == minLen[i]) {

	                    if (d < bestDigit[i]) {
	                        bestDigit[i] = d;
	                    }
	                }
	            }
	        }
	    }

	    isPrepared = true;
	}


	/*
	 * 求解单个查询
	 *
	 * 思路：
	 * 1. 先用 minLen 判断是否可行
	 * 2. 由于 minLen 只保证“位数最少”
	 *    我们再按字典序贪心构造答案
	 *
	 * 构造原则：
	 * 当前剩余火柴 curr
	 * 枚举数字 d
	 * 若：
	 *    minLen[curr - need[d]] == minLen[curr] - 1
	 * 则该 d 是合法选择
	 *
	 * 第一位不能选 0（防止前导零）
	 */
	static void solve(int n) throws Exception {

	    // 确保只预处理一次
	    if (!isPrepared) prepare();

	    // 无解情况
	    if (n < 2 || minLen[n] >= 1000000) {
	        fw.println("-1");
	        return;
	    }

	    StringBuilder sb = new StringBuilder();
	    int curr = n;

	    // 处理第一位（不能为 0）
	    for (int d = 1; d <= 9; d++) {
	        int c = need[d];

	        if (curr >= c && minLen[curr - c] == minLen[curr] - 1) {
	            sb.append(d);
	            curr -= c;
	            break;
	        }
	    }

	    // 处理后续位（可以为 0）
	    while (curr > 0) {

	        for (int d = 0; d <= 9; d++) {
	            int c = need[d];

	            if (curr >= c && minLen[curr - c] == minLen[curr] - 1) {
	                sb.append(d);
	                curr -= c;
	                break;
	            }
	        }
	    }

	    fw.println(sb.toString());
	}
        
    // ==================================================================⬆️
	static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() throws Exception {
            while (st == null || !st.hasMoreTokens()) {
                String l = br.readLine();
                if (l == null)
                    return null;
                st = new StringTokenizer(l);
            }
            return st.nextToken();
        }

        String nextLine() throws Exception {
            st = null;
            return br.readLine();
        }

        int nextInt() throws Exception {
            return Integer.parseInt(next());
        }

        double nextDouble() throws Exception {
            return Double.parseDouble(next());
        }

        long nextLong() throws Exception {
            return Long.parseLong(next());
        }
    }

    static class FastWriter {
        BufferedWriter bw;

        FastWriter() {
            bw = new BufferedWriter(new OutputStreamWriter(System.out));
        }

        void print(Object o) throws Exception {
            bw.write(o.toString());
        }

        void println(Object o) throws Exception {
            bw.write(o.toString());
            bw.newLine();
        }

        void flush() throws Exception {
            bw.flush();
        }

        void close() throws Exception {
            bw.close();
        }
    }
}