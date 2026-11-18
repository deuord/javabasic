package control;

import java.util.Scanner;

/**
 * 05 · 输入与输出
 *
 * 对应：廖雪峰《输入和输出》
 * 运行：IDEA 里点 main 左边的绿色三角，然后在下方 Run 窗口里输入内容并回车
 *
 * 本文演示：
 *   1. System.out.print / println / printf 三种输出
 *   2. Scanner 读取键盘输入
 *   3. nextInt() 之后接 nextLine() 的经典坑
 */
public class Demo05InputOutput {

    public static void main(String[] args) {

        // ═══════════════ 1. 输出 ═══════════════
        System.out.print("print 不换行，");
        System.out.print("所以这句接在后面");
        System.out.println();
        System.out.println("println 会自动换行");
        System.out.printf("%-10s|%5d|%.2f%n", "苹果", 3, 12.5);
        // %-10s 左对齐占 10 格，%5d 右对齐占 5 格，%.2f 保留两位小数，%n 换行

        // ═══════════════ 2. 输入 ═══════════════
        // Scanner 是 java.util 包里的类，用之前要 import
        Scanner sc = new Scanner(System.in);

        System.out.print("请输入你的名字：");
        String name = sc.nextLine();

        System.out.print("请输入你的年龄：");
        // 推荐做法：统一用 nextLine() 读成字符串，再自己转成数字
        int age = Integer.parseInt(sc.nextLine().trim());

        System.out.print("请输入你的身高（米）：");
        double height = Double.parseDouble(sc.nextLine().trim());

        System.out.println("你好 " + name + "，你今年 " + age + " 岁，身高 " + height + " 米");
        sc.close();

        // ═══════════════ 3. 经典坑：nextInt() 之后接 nextLine() ═══════════════
        // 如果这样写：
        //     int age2 = sc.nextInt();       // 只读走数字，回车符还留在缓冲区
        //     String s = sc.nextLine();      // 立刻读到空字符串 ""
        // 原因：nextInt 只消费数字，不消费那一下回车。
        // 两种解决办法：
        //   a) 上面这种：全部用 nextLine()，再 parse 成数字（最简单，推荐）
        //   b) 用完 nextInt() 后，多调一次 nextLine() 把回车吃掉
    }
}
