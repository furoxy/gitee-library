//https://www.luogu.com.cn/problem/P1162
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    //==================================================================⬇️
    
    static int[][] g;
    static boolean[][] v;
    static int n;
    static int[][] dr = {
    		{1, 0}, {-1, 0}, {0, -1}, {0, 1}
    };
    static List<int[]> path;
    public static void main(String[] args) throws Exception {
    	path = new ArrayList<>();
    	n = fr.nextInt();
    	g = new int[n + 1][n + 1];
    	v = new boolean[n + 1][n + 1];
    	for (int i = 0; i <= n; i++) {
    		g[0][i] = -1;
    		g[i][0] = -1;
    	}
    	for (int i = 1; i <= n; i++) {
    		for (int j = 1; j <= n; j++) {
    			g[i][j] = fr.nextInt();
    		}
    	}
    	for (int i = 1; i <= n; i++) {
    		for (int j = 1; j <= n; j++) {
    			if (!v[i][j] && g[i][j] == 0) {
    				path.clear();
    				boolean rs = dfs(i, j);
    				if (rs) {
    					for (int[] node : path) {
    						g[node[0]][node[1]] = 2;
    					}
    				}
    			}
    		}
    	}
    	for (int i = 1; i <= n; i++) {
    		for (int j = 1; j <= n; j++) {
    			fw.print(g[i][j] + " ");
    		}
    		fw.print("\n");
    	}
    	fw.close();
    }
    
    public static boolean dfs(int x, int y) {
    	if (x < 1 || x > n || y < 1 || y > n) {
    		return false;
    	}
    	if (g[x][y] == 1 || v[x][y]) {
    		return true;
    	}
    	v[x][y] = true;
    	path.add(new int[] {x, y});
    	boolean rs = true;
    	for (int[] d : dr) {
    		int nx = x + d[0];
    		int ny = y + d[1];
    		if (!dfs(nx, ny)) {
    			rs = false;
    		}
    	}
    	return rs;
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