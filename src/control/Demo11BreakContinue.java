package control;

/**
 * 11 · break 和 continue
 *
 * 对应：廖雪峰《break 和 continue》
 * 运行：IDEA 里点 main 左边的绿色三角
 *
 * 本文演示：
 *   1. break：立刻跳出整个循环
 *   2. continue：跳过本次，继续下一次
 *   3. 带标签的 break / continue：跳出多层嵌套循环
 */
public class Demo11BreakContinue {

    public static void main(String[] args) {

        // ═══════════════ 1. break：找到就停 ═══════════════
        // 找 1~100 里第一个同时能被 7 和 11 整除的数
        for (int i = 1; i <= 100; i++) {
            if (i % 7 == 0 && i % 11 == 0) {
                System.out.println("第一个能被 7 和 11 整除的数 = " + i);
                break;                  // 找到就跳出整个 for
            }
        }

        // ═══════════════ 2. continue：跳过本次，继续下一次 ═══════════════
        // 打印 1~20 里所有奇数
        System.out.print("1~20 的奇数：");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                continue;               // 偶数跳过，后面不执行，直接 i++
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // ═══════════════ 3. 带标签的 break：跳出多层循环 ═══════════════
        // 在嵌套循环里，break 只跳出"最内层"那一层
        System.out.println("--- 普通 break 只跳出内层 ---");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (j == 2) {
                    break;              // 只跳出 j 这层，i 这层还在继续
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }

        // 想一次跳出两层，给外层循环起个标签
        System.out.println("--- 带标签的 break ---");
        outer:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i * j == 6) {
                    System.out.println("找到 i*j=6 的组合：i=" + i + ", j=" + j);
                    break outer;        // 直接跳出 outer 标记的那一层
                }
            }
        }

        // ═══════════════ 4. 带标签的 continue ═══════════════
        System.out.println("--- 带标签的 continue ---");
        outer2:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (j == 2) {
                    continue outer2;    // 跳过 i 这一轮剩下的 j，直接进入下一轮 i
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }
    }
}
