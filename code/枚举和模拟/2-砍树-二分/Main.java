//https://www.luogu.com.cn/problem/P1873#ide

import java.io.*;
import java.math.*;
import java.util.*;

public class Main {
	static FastReader fr = new FastReader();
	static FastWriter fw = new FastWriter();

	// ==================================================================⬇️

	public static void main(String[] args) throws Exception {
		int n = fr.nextInt();
		int m = fr.nextInt();
		int[] tree = new int[n];
		int l = 0;
		for (int i = 0; i < n; i++) {
			int v = fr.nextInt();
			tree[i] = v;
		}
		Arrays.sort(tree);
		int r = tree[n - 1] + 1;
		while (l < r) {
			int mid = l + (r - l) / 2;
			if (isValid(tree, m, mid)) {
				l = mid + 1;
			} else {
				r = mid;
			}
		}
		fw.println(r - 1);
		fw.close();
	}
	
	static boolean isValid(int[] arr, int tgt, int v) {
		long sum = 0;
		for (int i = arr.length - 1; i >= 0; i--) {
			if (arr[i] <= v) {
				break;
			} else {
				sum += (arr[i] - v);
			}
		}
		return sum >= tgt;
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