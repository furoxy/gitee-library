//https://www.luogu.com.cn/problem/P1102
import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();
    //==================================================================⬇️
    
    public static void main(String[] args) throws Exception {
    	long rs = 0;
        int n = fr.nextInt();
        int c = fr.nextInt();
        long arr[] = new long[n];
        for (int i = 0; i < n; i++) {
        	arr[i] = fr.nextLong();
        }
        Arrays.sort(arr);
        int l,r;
        l = r = 0;
        for (int i = 0; i < n; i++) {
        	long tgt = arr[i] - c;
        	while (l < n && arr[l] < tgt) {
        		l++;
        	}
        	while (r < n && arr[r] <= tgt) {
        		r++;
        	}
        	if (l < n && arr[l] == tgt) {
        		rs += r - l;
        	}
        }
        fw.println(rs);
        fw.flush();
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