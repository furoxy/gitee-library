//https://www.luogu.com.cn/problem/P8628
import java.util.*;
class Main {
    static int n;
    static boolean[][] vs;
    static char[][] tb;
    static int[][] dr = {
        {0, 1}, {0, -1}, {-1, 0}, {1, 0}
    };
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        vs = new boolean[n][n];
        tb = new char[n][n];
        int sx = -1; int sy = -1; int ey = -1; int ex = -1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                tb[i][j] = sc.next().charAt(0);
                if (tb[i][j] == 'A') {
                    sx = i;
                    sy = j;
                } else if (tb[i][j] == 'B') {
                    ex = i;
                    ey = j;
                }
            }
        }
        int rs = bfs(sx, sy, ex, ey);
        System.out.println(rs);
    } 

    static int bfs(int sx, int sy, int ex, int ey) {
        Queue<int[]> qu = new ArrayDeque<>();
        vs[sx][sy] = true;
        qu.offer(new int[] {sx, sy, 0});
        while (!qu.isEmpty()) {
            int[] cu = qu.poll();
            int dist = cu[2];
            if (cu[0] == ex && cu[1] == ey)
                return dist;
            for (int[] d : dr) {
                int x = cu[0] + d[0];
                int y = cu[1] + d[1];
                if (x >= 0  && x < n && y >= 0  && y < n && vs[x][y] == false) {
                    if (canGo(tb[cu[0]][cu[1]], tb[x][y])) {
                        vs[x][y] = true;
                        qu.offer(new int[] {x, y, dist + 1});
                    }
                }
            }
        }
        return -1;
    }

    static boolean canGo(char a, char b) {
        if (a == 'A' || b == 'B') 
        	return true;
        return a != b;
    }
}