package basic;


import java.util.Scanner;

/**
 * 02 · 整数运算、浮点数运算、布尔运算
 *
 * 对应：廖雪峰《整数运算》《浮点数运算》《布尔运算》
 * 运行：IDEA 里点 main 左边的绿色三角
 *
 * 本文演示：
 *   1. 整数：四则运算、整除、取余、溢出、自增、复合赋值、移位、位运算
 *   2. 浮点数：Math 工具类、精度误差、强制转换
 *   3. 布尔：关系运算、逻辑运算、短路求值
 *   4. 综合：解一元二次方程
 */
public class Demo02Operators {

    public static void main(String[] args) {

        // ═══════════════ 1. 整数四则运算 ═══════════════
        int a = 7, b = 2;
        System.out.println("7 + 2 = " + (a + b));       // 9
        System.out.println("7 - 2 = " + (a - b));       // 5
        System.out.println("7 * 2 = " + (a * b));       // 14
        System.out.println("7 / 2 = " + (a / b));       // 3  整数除法，小数直接丢掉
        System.out.println("7 % 2 = " + (a % b));       // 1  取余
        System.out.println("7.0 / 2 = " + (7.0 / 2));   // 3.5  有一个是浮点，结果就是浮点
        System.out.println("-7 % 2 = " + (-7 % 2));     // -1  余数的符号跟被除数走
        // 除以 0：整数会抛异常，浮点不会
        // System.out.println(a / 0);     // ArithmeticException: / by zero
        System.out.println("7.0 / 0 = " + (7.0 / 0));   // Infinity
        // ═══════════════ 2. 溢出 ═══════════════
        int max = Integer.MAX_VALUE;
        System.out.println("int 最大值     = " + max);
        System.out.println("int 最大值 + 1 = " + (max + 1));   // 绕回最小值 -2147483648

        // ═══════════════ 3. 自增自减、复合赋值 ═══════════════
        int i = 0;
        i++;        // i = 1
        i--;        // i = 0
        i += 5;     // i = 5
        i *= 2;     // i = 10
        i /= 3;     // i = 3
        System.out.println("i = " + i);

        // ++ 在前和在后的区别：单独用没区别，参与表达式时才有
        int x = 0;
        System.out.println("x++ 的值 = " + (x++));   // 0，先取值，再加 1
        System.out.println("之后 x   = " + x);       // 1
        System.out.println("++x 的值 = " + (++x));   // 2，先加 1，再取值

        // ═══════════════ 4. 移位和位运算（了解即可，日常业务很少用） ═══════════════
        int n = 7;                                  // 二进制 111
        System.out.println("7 << 1 = " + (n << 1)); // 14  左移一位 = ×2
        System.out.println("7 >> 1 = " + (n >> 1)); // 3   右移一位 = ÷2（向下取整）
        System.out.println("7 & 2  = " + (n & 2));  // 2   按位与
        System.out.println("7 | 8  = " + (n | 8));  // 15  按位或
        System.out.println("7 ^ 2  = " + (n ^ 2));  // 5   按位异或
        System.out.println("~7     = " + (~n));     // -8  按位取反

        // ═══════════════ 5. 浮点数运算 ═══════════════
        double d = 3.14;
        System.out.println("d = " + d);
        System.out.println("Math.sqrt(2)   = " + Math.sqrt(2));
        System.out.println("Math.pow(2,10) = " + Math.pow(2, 10));
        System.out.println("Math.abs(-5)   = " + Math.abs(-5));
        System.out.println("Math.max(3,8)  = " + Math.max(3, 8));
        System.out.println("Math.round(3.6)= " + Math.round(3.6));   // 4，四舍五入

        // 精度问题：浮点数存的是近似值
        System.out.println("0.1 + 0.2 = " + (0.1 + 0.2));             // 0.30000000000000004

        // 强制转换：直接截断小数部分，不做四舍五入
        System.out.println("(int) 12.7        = " + (int) 12.7);        // 12
        System.out.println("(int) -12.7       = " + (int) -12.7);       // -12
        System.out.println("(int) (12.7 + 0.5) = " + (int) (12.7 + 0.5)); // 13  四舍五入的土办法
        System.out.println("(int) 1.2e20      = " + (int) 1.2e20);     // 2147483647  超范围被截到最大值

        // ═══════════════ 6. 布尔运算 ═══════════════
        boolean t = true;
        System.out.println("5 > 3      = " + (5 > 3));
        System.out.println("5 >= 5     = " + (5 >= 5));
        System.out.println("5 == 5     = " + (5 == 5));
        System.out.println("5 != 5     = " + (5 != 5));
        System.out.println("t && false = " + (t && false));
        System.out.println("t || false = " + (t || false));
        System.out.println("!t         = " + (!t));

        // 短路：&& 左边 false 时右边不执行，所以下面不会除零
        int zero = 0;
        boolean safe = (zero != 0) && (10 / zero > 1);
        System.out.println("短路结果 = " + safe);

        // ═══════════════ 7. 综合：解一元二次方程 ax² + bx + c = 0 ═══════════════
        double A = 1.0, B = 3.0, C = -4.0;
        double delta = B * B - 4 * A * C;
        if (delta < 0) {
            System.out.println("方程无实数根");
        } else {
            double r1 = (-B + Math.sqrt(delta)) / (2 * A);
            double r2 = (-B - Math.sqrt(delta)) / (2 * A);
            System.out.printf("x1 = %.1f, x2 = %.1f%n", r1, r2);   // 1.0, -4.0
        }
    }
}
