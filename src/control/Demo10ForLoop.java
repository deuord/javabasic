package control;

/**
 * 10 · for 循环
 *
 * 对应：廖雪峰《for 循环》
 * 运行：IDEA 里点 main 左边的绿色三角
 *
 * 本文演示：
 *   1. for 的三段结构：初始化 ; 条件 ; 更新
 *   2. 遍历数组（普通 for 和 for-each）
 *   3. 嵌套循环（九九乘法表）
 *   4. for 的几种变体
 */
public class Demo10ForLoop {

    public static void main(String[] args) {

        // ═══════════════ 1. 标准 for ═══════════════
        // 执行顺序：初始化 → 判断条件 → 循环体 → 更新 → 判断条件 → ...
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 倒着数
        for (int i = 5; i > 0; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 步长为 2：打印 0 2 4 6 8
        for (int i = 0; i < 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        // ═══════════════ 2. 遍历数组 ═══════════════
        int[] scores = {90, 85, 77, 100};

        // 普通 for：能拿到下标
        int total = 0;
        for (int i = 0; i < scores.length; i++) {
            System.out.println("scores[" + i + "] = " + scores[i]);
            total += scores[i];
        }
        System.out.println("总分 = " + total + "，平均 = " + (double) total / scores.length);

        // for-each（增强 for）：只关心元素，不关心下标，写法更短
        for (int s : scores) {
            System.out.print(s + " ");
        }
        System.out.println();

        // 字符串数组
        String[] names = {"张三", "李四", "王五"};
        for (String name : names) {
            System.out.println("你好，" + name);
        }

        // ═══════════════ 3. 嵌套循环：九九乘法表 ═══════════════
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("%d×%d=%-4d", j, i, i * j);
            }
            System.out.println();
        }

        // ═══════════════ 4. 变体 ═══════════════
        // 多个变量
        for (int i = 0, j = 10; i < j; i++, j--) {
            System.out.println("i=" + i + ", j=" + j);
        }

        // 死循环写法（等价于 while (true)）
        // for (;;) { ... break; }

        // 只写条件
        // int k = 0;
        // for (; k < 3; ) { k++; }
    }
}
