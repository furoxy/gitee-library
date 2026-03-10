//https://www.luogu.com.cn/problem/B4158
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    // ==================================================================⬇️

    static int[] rs;
    public static void main(String[] args) throws Exception {
    	int n = fr.nextInt();
    	rs = new int[n];
    	Arrays.fill(rs, Integer.MAX_VALUE);
    	for (int i = 0; i < n; i++) {
    		String line = fr.next();
    		dfs(line, 0, 0, i);
    	}
    	for (int i = 0; i < n; i++) {
    		if (rs[i] == Integer.MAX_VALUE) {
    			rs[i] = -1;
    		}
    		fw.println(rs[i]);
    	}
    	fw.close();
    }
    
    public static void dfs(String l, int p, int ct, int id) {
    	if (ct >= rs[id]) {
    		return;
    	}
    	if (p == l.length()) {
    		if (gotcha(ct)) {
    			rs[id] = ct;
    		}
    		return;
    	}
    	char c = l.charAt(p);
    	if (c != '*') {
    		dfs(l, p + 1, ct * 10 + c - '0', id);
    	} else {
    		for (int i = 0; i < 10; i++) {
    			dfs(l, p + 1, ct * 10 + i, id);
    		}
    	}
    }
    
    public static boolean gotcha(int x) {
    	if (x < 2) {
    		return false;
    	}
    	if (x == 2 || x == 3) {
    		return true;
    	}
    	if (x % 2 == 0 || x % 3 == 0) {
    		return false;
    	}
    	for (int i = 5; i * i <= x; i += 6) {
    		if (x % i == 0 || x % (i + 2) == 0) {
    			return false;
    		}
    	}
    	return true;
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