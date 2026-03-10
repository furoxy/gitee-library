//https://www.luogu.com.cn/problem/P10386
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    // ==================================================================⬇️

    static char[][] g;
    static int rs = 0;
    static int[] dx = {0, 1, 1, 1};
    static int[] dy = {1, 0, 1, -1};
    public static void main(String[] args) throws Exception {
    	g = new char[5][5];
    	for (int i = 0; i < 5; i++) {
    		for (int j = 0; j < 5; j++) {
    			g[i][j] = 'e';
    		}
    	}
    	dfs(0, 0, 0, 0);
    	fw.println(rs);
    	fw.close();
    }
    
    public static void dfs(int x, int y, int w, int b) {
        if (x == 5) {
            rs++;
            return;
        }
        int nx = (y == 4) ? x + 1 : x;
        int ny = (y + 1) % 5;
        if (w < 13) {
            g[x][y] = 'w';
            if (isValid())
                dfs(nx, ny, w + 1, b);
            g[x][y] = 'e';
        }

        if (b < 12) {
            g[x][y] = 'b';
            if (isValid())
                dfs(nx, ny, w, b + 1);
            g[x][y] = 'e';
        }
    }

    
    public static boolean isValid() {
        int x = -1, y = -1;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (g[i][j] != 'e') {
                    x = i;
                    y = j;
                }
            }
        }
        if (x == -1) return true;
        char c = g[x][y];
        for (int d = 0; d < 4; d++) {
            int count = 1;
            int nx = x, ny = y;
            while (true) {
                nx += dx[d];
                ny += dy[d];

                if (nx < 0 || nx >= 5 || ny < 0 || ny >= 5 || g[nx][ny] != c)
                    break;
                count++;
            }
            nx = x;
            ny = y;
            while (true) {
                nx -= dx[d];
                ny -= dy[d];

                if (nx < 0 || nx >= 5 || ny < 0 || ny >= 5 || g[nx][ny] != c)
                    break;

                count++;
            }
            if (count >= 5)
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