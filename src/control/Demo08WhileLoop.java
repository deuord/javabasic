package control;

/**
 * 08 · while 循环
 *
 * 对应：廖雪峰《while 循环》
 * 运行：IDEA 里点 main 左边的绿色三角
 *
 * 本文演示：
 *   1. 基本 while：先判断，再执行，可能一次都不执行
 *   2. 用 while 做累加、求最大公约数
 *   3. while (true) + break 的写法
 */
public class Demo08WhileLoop {

    public static void main(String[] args) {

        // ═══════════════ 1. 基本 while ═══════════════
        int sum = 0;
        int i = 1;
        while (i <= 100) {      // 条件为 true 就继续
            sum += i;
            i++;                // 一定要记得改条件变量，否则死循环
        }
        System.out.println("1 + 2 + ... + 100 = " + sum);

        // ═══════════════ 2. 条件一开始就是 false，一次都不执行 ═══════════════
        int n = 0;
        while (n > 0) {
            System.out.println("这句永远不会执行");
            n--;
        }
        System.out.println("循环一次都没进，n = " + n);

        // ═══════════════ 3. 辗转相除法求最大公约数 ═══════════════
        int a = 48, b = 18;
        int x = a, y = b;
        while (y != 0) {
            int r = x % y;
            x = y;
            y = r;
        }
        System.out.println(a + " 和 " + b + " 的最大公约数 = " + x);

        // ═══════════════ 4. while (true) + break ═══════════════
        // 不知道要循环多少次时，常用"死循环 + 条件 break"
        int count = 0;
        while (true) {
            count++;
            if (count * count > 50) {
                System.out.println("第一个平方大于 50 的数是 " + count);
                break;          // 跳出循环
            }
        }
    }
}
