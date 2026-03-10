public class FibonacciMatrix {
    private static final long MOD = 1000000007; // 常用模数

    /**
     * 计算第 n 个斐波那契数 (算法 3: 矩阵快速幂)
     * 时间复杂度: O(log n)
     */
    public static long getFibonacci(long n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;

        // 初始矩阵 A = [[1, 1], [1, 0]]
        long[][] A = {
            {1, 1},
            {1, 0}
        };

        // 计算 A^(n-1)
        long[][] resultMatrix = matrixPower(A, n - 1);

        // 根据公式，F(n) 对应 A^(n-1) 的第一行第一列元素 (当初始向量为 [F1, F0] 即 [1, 0])
        return resultMatrix[0][0];
    }

    // 矩阵快速幂核心逻辑
    private static long[][] matrixPower(long[][] a, long n) {
        // 单位矩阵 I = [[1, 0], [0, 1]]，相当于乘法中的 "1"
        long[][] res = {
            {1, 0},
            {0, 1}
        };
        
        while (n > 0) {
            if ((n & 1) == 1) {
                res = multiply(res, a);
            }
            a = multiply(a, a);
            n >>= 1; // n = n / 2
        }
        return res;
    }

    // 2x2 矩阵乘法
    private static long[][] multiply(long[][] a, long[][] b) {
        long[][] c = new long[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                c[i][j] = (a[i][0] * b[0][j] + a[i][1] * b[1][j]) % MOD;
            }
        }
        return c;
    }

    public static void main(String[] args) {
        long n = 100; 
        System.out.println("第 " + n + " 个斐波那契数 (mod " + MOD + ") 是: " + getFibonacci(n));
    }
}