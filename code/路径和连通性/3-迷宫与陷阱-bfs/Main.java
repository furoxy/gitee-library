//https://www.luogu.com.cn/problem/P8673
import java.util.*;
import java.io.*;

class Main {
	static class FastReader {
		BufferedReader br;
		StringTokenizer st;

		FastReader() {
			br = new BufferedReader(new InputStreamReader(System.in));
		}

		String next() throws Exception {
			while (st == null || !st.hasMoreElements()) {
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

	static char[][] tb;
	static boolean[][][] vs;
	static int n;
	static int k;
	static int[][] dr = new int[][] { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 } };

	public static void main(String[] args) throws Exception {
		FastReader fr = new FastReader();
		FastWriter fw = new FastWriter();
		n = fr.nextInt();
		k = fr.nextInt();
		tb = new char[n][n];
		vs = new boolean[n][n][k + 1];
		for (int i = 0; i < n; i++) {
		    String row = fr.next(); 
		    for (int j = 0; j < n; j++) {
		        tb[i][j] = row.charAt(j);
		    }
		}
		int rs = bfs(0, 0, n - 1, n - 1);
		fw.println(rs);
		fw.flush();
	}

	static int bfs(int sx, int sy, int ex, int ey) {
		vs[sx][sy][0] = true;
		Queue<int[]> qu = new ArrayDeque<>();
		qu.offer(new int[] {sx, sy, 0, 0});
		while (!qu.isEmpty()) {
			int[] cu = qu.poll();
			int cx = cu[0];
			int cy = cu[1];
			int dist = cu[2];
			int ct = cu[3];
			if (cx == ex && cy == ey) return dist;
			for (int[] d : dr) {
				int nx = cx + d[0];
				int ny = cy + d[1];
				int nt = 0;
				if (nx >= 0 && nx < n && ny >= 0 && ny < n 
						&& tb[nx][ny] != '#' && !(tb[nx][ny] == 'X' && ct == 0)) {
					if (tb[nx][ny] == '%') {
						nt = k;
					} else {
						nt = (ct > 0) ? (ct - 1) : 0;
					}
					if (!vs[nx][ny][nt]) {
						vs[nx][ny][nt] = true;
						qu.offer(new int[] {nx, ny, dist + 1, nt});
					}
				}
			}
		}
		return -1;
	}
}