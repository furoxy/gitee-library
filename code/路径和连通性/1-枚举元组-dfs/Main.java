import java.util.*;
import java.io.*;
public class Main {
	static FastWriter fw = new FastWriter();
	static FastReader fr = new FastReader();
	
//=========================================================================//	
	
	    static int n, k;
	    static int[] path; // 用来记录当前路径上的数字
	    static StringBuilder sb = new StringBuilder();

	    public static void main(String[] args) throws Exception {
	        n = fr.nextInt(); // 序列长度
	        k = fr.nextInt(); // 数字范围 [1, k]
	        
	        path = new int[n];
	        dfs(0);
	        
	        fw.println(sb.toString());
	        fw.close();
	    }

	    static void dfs(int index) {
	        // 1. 终止条件：填满了 n 个数字
	        if (index == n) {
	            for (int i = 0; i < n; i++) {
	                sb.append(path[i]).append(i == n - 1 ? "" : " ");
	            }
	            sb.append("\n");
	            return;
	        }

	        // 2. 这里的循环保证了“字典序”：从小到大尝试每一个数字
	        for (int i = 1; i <= k; i++) {
	            path[index] = i; // 尝试填入 i
	            dfs(index + 1);  // 递归处理下一个位置
	            
	            // 注意：由于 path[index] 会被下一轮循环直接覆盖，
	            // 所以在这个简单的场景下不需要显式的“回溯”操作（如 path[index] = 0）。
	        }
	    }
	
//=========================================================================//
	
	static class FastReader {
		BufferedReader br;
		StringTokenizer st;
		FastReader() {
			br = new BufferedReader(new InputStreamReader(System.in));
		}
		String next() throws Exception {
			while (st == null || !st.hasMoreElements()) {
				String line = br.readLine();
				if (line == null) return null;
				st = new StringTokenizer(line);
			}
			return st.nextToken();
		}
		int nextInt() throws Exception {
			return Integer.parseInt(next());
		}
		long nextLong() throws Exception {
			return Long.parseLong(next());
		}
		double nextDouble() throws Exception {
			return Double.parseDouble(next());
		}
		String nextLine() throws Exception {
			st = null;
			return br.readLine();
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
