package control;

import java.util.Random;
import java.util.Scanner;

/**
 * 12 · 综合练习：彩票案例
 *
 * 来源：你自己写的 lucky.java，这里整理成标准写法
 * 运行：IDEA 里点 main 左边的绿色三角，然后输入一个 7 位数
 *
 * 综合了：Scanner 输入、Random 随机数、if 判断
 *
 * 顺便修正原代码的一个小 bug：
 *   原来写的是 (int)(Math.random() * 10000000)
 *   → 结果可能是 0、888 这种不足 7 位的数，程序仍然会拿它跟你比
 *   现在用 nextInt(9_000_000) + 1_000_000
 *   → 范围固定在 1000000 ~ 9999999，保证是 7 位数
 */
public class Demo12LotteryExercise {

    public static void main(String[] args) {
        // 1. 生成开奖号码（7 位数）
        Random random = new Random();
        int lucky = random.nextInt(9_000_000) + 1_000_000;

        // 2. 读取用户购买的号码
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入你买的 7 位彩票号码：");
        int mine = Integer.parseInt(sc.nextLine().trim());

        // 3. 比较
        if (mine == lucky) {
            System.out.println("恭喜你，中奖了！");
        } else {
            // %07d 表示不足 7 位前面补 0，方便对号码
            System.out.printf("很遗憾，没有中奖。开奖号码是 %07d，你买的是 %07d%n", lucky, mine);
        }

        sc.close();
    }
}
