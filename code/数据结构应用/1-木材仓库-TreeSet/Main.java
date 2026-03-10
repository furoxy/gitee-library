//https://www.luogu.com.cn/problem/P5250#ide

import java.io.*;
import java.util.*;

public class Main {
    static FastReader fr = new FastReader();
    static FastWriter fw = new FastWriter();
    //==================================================================⬇️
    
    static TreeSet<Long> set = new TreeSet<>();
    public static void main(String[] args) throws Exception {
    	int m = fr.nextInt();
    	for (int i = 0; i < m; i++) {
    		int op = fr.nextInt();
    		long wl = fr.nextLong();
    		if (op == 1) {
    			if (set.contains(wl)) {
    				fw.println("Already Exist");
    			} else {
    				set.add(wl);
    			}
    		} else {
    			if (set.isEmpty()) {
    				fw.println("Empty");
    			} else if (set.contains(wl)) {
    				fw.println(wl);
    				set.remove(wl);
    			} else {
    				Long l = set.lower(wl);
    				Long r = set.higher(wl);
    				if (l == null) {
    					fw.println(r);
    					set.remove(r);
    				} else if (r == null) {
    					fw.println(l);
    					set.remove(l);
    				} else {
    					if (wl - l <= r - wl) {
    						fw.println(l);
    						set.remove(l);
    					} else {
    						fw.println(r);
    						set.remove(r);
    					}
    				}
    			}
    		}
    	}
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