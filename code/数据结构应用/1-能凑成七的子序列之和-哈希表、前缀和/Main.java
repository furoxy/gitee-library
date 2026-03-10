//https://www.luogu.com.cn/problem/P3131
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    //==================================================================⬇️
    
    public static void main(String[] args) throws Exception {
    	int n = fr.nextInt();
    	long[] sum = new long[n + 1];
    	sum[0] = 0;
    	int rs = 0;
    	Map<Long, Integer> map = new HashMap<>();
    	map.put(0L, 0);
    	for (int i = 1; i <= n; i++) {
    		sum[i] = sum[i - 1] + fr.nextLong();
    		long tgt = sum[i] % 7L;
    		if (map.containsKey(tgt)) {
    			rs = Math.max(i - map.get(tgt), rs);
    		} else {
    			map.put(tgt, i);
    		}
    	}
    	fw.println(rs);
    	fw.close();
    }
    
    // =================================================================⬆️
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