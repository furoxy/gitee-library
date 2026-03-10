/**
 * 判断一个数是否为质数（素数）
 * 质数定义：大于1的自然数，除了1和它自身以外不再有其他因数
 */
public class PrimeNumber {
    
    /**
     * 高效判断一个数是否为质数
     * 时间复杂度：O(√n)，空间复杂度：O(1)
     * 
     * 优化策略：
     * 1. 排除小于2的数
     * 2. 单独处理2和3这两个特殊质数
     * 3. 排除偶数（2的倍数）和3的倍数
     * 4. 只检查形如6n±1的数（6k±1优化）
     * 
     * 原理：所有大于3的质数都可以表示为6n±1的形式
     * 因为6n、6n+2、6n+3、6n+4都能被2或3整除
     * 
     * @param n 待判断的长整型数
     * @return true表示是质数，false表示不是质数
     */
    public static boolean isPrime(long n) {
        // 1. 基础判断：小于2的数都不是质数
        if (n < 2) return false;
        
        // 2. 特殊处理：2和3是质数
        if (n == 2 || n == 3) return true;
        
        // 3. 优化：快速排除能被2或3整除的数
        // 质数必须大于3且不能被2或3整除
        if (n % 2 == 0 || n % 3 == 0) return false;
        
        // 4. 核心优化：从5开始，每次检查i和i+2，步长为6
        // i = 5, 11, 17, 23, 29... (6k-1)
        // i+2 = 7, 13, 19, 25, 31... (6k+1)
        for (long i = 5; i * i <= n; i += 6) {
            // 检查n是否能被i或i+2整除
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;  // 如果能整除，不是质数
            }
        }
        
        // 所有可能的因数都检查完毕，没有找到因数，是质数
        return true;
    }
    
    /**
     * 打印从1到n之间的所有质数
     * @param n 上限值
     */
    public static void printPrimes(int n) {
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
                count++;
                // 每10个数换行，便于阅读
                if (count % 10 == 0) {
                    System.out.println();
                }
            }
        }
        System.out.println("\n共找到 " + count + " 个质数");
    }
    
    /**
     * 格式化打印质数，每行固定数量，并统计总数
     * @param n 上限值
     */
    public static void printPrimesFormatted(int n) {
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (isPrime(i)) {
                // 格式化输出，每个数字占4位，右对齐
                System.out.printf("%4d", i);
                count++;
                // 每行显示8个数字
                if (count % 8 == 0) {
                    System.out.println();
                }
            }
        }
        System.out.println("\n总计：" + count + " 个质数");
    }

    public static void main(String[] args) {
        // ========== 测试用例 ==========
        System.out.println("====== 质数判断测试 ======");
        
        // 测试1：边界值测试
        System.out.println("0 是质数吗？" + isPrime(0));      // false
        System.out.println("1 是质数吗？" + isPrime(1));      // false
        System.out.println("2 是质数吗？" + isPrime(2));      // true
        System.out.println("3 是质数吗？" + isPrime(3));      // true
        
        // 测试2：小数值测试
        System.out.println("5 是质数吗？" + isPrime(5));      // true
        System.out.println("9 是质数吗？" + isPrime(9));      // false (3×3)
        System.out.println("17 是质数吗？" + isPrime(17));    // true
        System.out.println("21 是质数吗？" + isPrime(21));    // false (3×7)
        
        // 测试3：较大数值测试
        System.out.println("97 是质数吗？" + isPrime(97));    // true
        System.out.println("100 是质数吗？" + isPrime(100));  // false
        System.out.println("997 是质数吗？" + isPrime(997));  // true
        
        // 测试4：打印100以内的所有质数
        System.out.println("\n====== 100以内的质数 ======");
        printPrimes(100);
        
        // 测试5：打印1-50之间的质数并格式化输出
        System.out.println("\n\n====== 1-50的质数（带格式） ======");
        printPrimesFormatted(50);
    }
}