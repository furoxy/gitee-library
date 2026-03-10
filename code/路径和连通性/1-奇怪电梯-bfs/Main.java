//https://www.luogu.com.cn/problem/P1135
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();

    //==================================================================⬇️

    public static void main(String[] args) throws Exception {
    	int n = fr.nextInt();
    	int a = fr.nextInt();
    	int b = fr.nextInt();
    	int[] k = new int[n];
    	int[] dist = new int[n];
    	Arrays.fill(dist, -1);
    	int rs = -1;
    	for (int i = 0; i < n; i++) {
    		k[i] = fr.nextInt();
    	}
    	Queue<Integer> qu = new ArrayDeque<>();
    	qu.offer(a - 1);
    	dist[a - 1] = 0;
    	while (!qu.isEmpty()) {
    		int s = qu.poll();
    		if (s == b - 1) {
    			rs = dist[s];
    			break;
    		}
    		int n1 = s + k[s];
    		int n2 = s - k[s];
    		if (n1 >= 0 && n1 < n && dist[n1] == -1) {
    			qu.offer(n1);
    			dist[n1] = dist[s] + 1;
    		}
    		if (n2 >= 0 && n2 < n && dist[n2] == -1) {
    			qu.offer(n2);
    			dist[n2] = dist[s] + 1;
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