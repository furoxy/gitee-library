//https://www.luogu.com.cn/problem/P1219
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    // ==================================================================⬇️

    static int n;
    static boolean[][] g;
    static boolean[] col, gd, dg;
    static int num = 0;
    public static void main(String[] args) throws Exception {
    	n = fr.nextInt();
    	g = new boolean[n][n];
    	col = new boolean[n];
    	gd = new boolean[2 * n - 1];
    	dg = new boolean[2 * n - 1];
    	dfs(0, 0);
    	fw.println(num);
    	fw.close();
    }
    
    public static void dfs(int r, int ct) throws Exception {
    	if (ct == n) {
    		if (++num <= 3) {
    			for (int i = 0; i < n; i++) {
        			for (int j = 0; j < n; j++) {
        				if (g[i][j]) {
        					fw.print((j + 1) + " ");
        				}
        			}
        		}
        		fw.print("\n");
    		}
    		return;
    	}
    	for (int i = 0; i < n; i++) {
    		if (isValid(r, i)) {
    	    	//gd:y = x + [1-n ~ n-1]
    	    	//dg:y = -x + [0 ~ 2n-2]
    			g[r][i] = true;
    			col[i] = gd[i - r + n - 1] = dg[i + r] = true;
    			dfs(r + 1, ct + 1);
    			g[r][i] = false;
    			col[i] = gd[i - r + n - 1] = dg[i + r] = false;
    		}
    	}
    }
    
    public static boolean isValid(int x, int y) {
    	//gd:y = x + [1-n ~ n-1]
    	//dg:y = -x + [0 ~ 2n-2]
    	if (col[y] || gd[y - x + n - 1] || dg[y + x]) {
    		return false;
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