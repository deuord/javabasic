package control;

/**
 * 09 · do-while 循环
 *
 * 对应：廖雪峰《do while 循环》
 * 运行：IDEA 里点 main 左边的绿色三角
 *
 * 本文演示：
 *   1. do-while：先执行一次，再判断
 *   2. 和 while 的关键区别：至少执行一次
 *   3. 典型场景：先做、再决定要不要继续
 */
public class Demo09DoWhileLoop {

    public static void main(String[] args) {

        // ═══════════════ 1. 基本 do-while：至少执行一次 ═══════════════
        int i = 0;
        do {
            System.out.println("do-while 执行了第 " + (i + 1) + " 次");
            i++;
        } while (i < 3);

        // ═══════════════ 2. 条件一开始就为 false，差别就出来了 ═══════════════
        int n = 0;
        while (n > 0) {
            System.out.println("while：这句不会执行");
        }

        do {
            System.out.println("do-while：条件 false，但这句仍然执行了一次");
        } while (n > 0);

        // ═══════════════ 3. 实用例子：统计一个整数有几位 ═══════════════
        int num = 12345;
        int temp = Math.abs(num);
        int digits = 0;
        do {
            digits++;
            temp /= 10;
        } while (temp > 0);
        System.out.println(num + " 是 " + digits + " 位数");

        // 注意：如果 num 是 0，do-while 也能正确得到 1 位；
        // 用 while (temp > 0) 的话 0 会得到 0 位，这就是 do-while 的价值
    }
}
