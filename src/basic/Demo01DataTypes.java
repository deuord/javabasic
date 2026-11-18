package basic;

/**
 * 01 · 变量与数据类型：整数、浮点数、布尔
 *
 * 对应：廖雪峰《变量和数据类型》/ 黑马《Java 基础》
 * 运行：IDEA 里点 main 左边的绿色三角
 *
 * 本文演示：
 *   1. 四种整数类型（byte / short / int / long）和它们的范围
 *   2. 四种字面量写法（十进制、十六进制、二进制、下划线分隔）
 *   3. 浮点数 float / double 以及精度问题
 *   4. 布尔值和关系、逻辑运算
 *   5. 类型转换：自动提升 与 强制转换
 *   6. 常量 final 与类型推断 var
 */
public class Demo01DataTypes {

    public static void main(String[] args) {

        // ═══════════════ 1. 整数：四种，区别只是"能装多大" ═══════════════
        byte b = 127;                     // -128 ~ 127
        short s = 32767;                  // -32768 ~ 32767
        int i = 2147483647;               // -21 亿 ~ 21 亿，最常用
        long l = 9000000000000000000L;    // 超过 int 范围，结尾必须加 L

        System.out.println("byte  = " + b);
        System.out.println("short = " + s);
        System.out.println("int   = " + i);
        System.out.println("long  = " + l);
        System.out.println("int 最大值 = " + Integer.MAX_VALUE);
        System.out.println("int 最小值 = " + Integer.MIN_VALUE);

        // 溢出：超过范围不会报错，会"绕回去"（和 Go 一样）
        int overflow = Integer.MAX_VALUE + 1;
        System.out.println("Integer.MAX_VALUE + 1 = " + overflow);   // -2147483648

        // ═══════════════ 2. 同一个数，四种写法 ═══════════════
        System.out.println("十进制   100        = " + 100);
        System.out.println("十六进制 0xff0000   = " + 0xff0000);        // 16711680
        System.out.println("二进制   0b1000000000 = " + 0b1000000000);   // 512
        System.out.println("下划线   2_000_000_000 = " + 2_000_000_000); // 只是好看，编译时忽略
        System.out.println("八进制   010        = " + 010);             // 8，容易踩坑，别用

        // ═══════════════ 3. 浮点数：float 和 double ═══════════════
        double d = 3.14;
        float f = 3.14f;                  // float 必须加 f，否则 3.14 默认是 double
        double sci = 1.23e4;              // 科学计数法 = 12300.0

        System.out.println("double = " + d);
        System.out.println("float  = " + f);
        System.out.println("1.23e4 = " + sci);

        // 浮点数算不准是通病（IEEE 754 标准），所有语言都一样
        System.out.println("0.1 + 0.2 = " + (0.1 + 0.2));            // 0.30000000000000004
        System.out.println("0.1 + 0.2 == 0.3 ? " + (0.1 + 0.2 == 0.3)); // false
        System.out.println("1.0 / 3   = " + (1.0 / 3));

        // ═══════════════ 4. 布尔：只有 true / false ═══════════════
        boolean ok = true;
        System.out.println("3 > 2        = " + (3 > 2));
        System.out.println("3 >= 3       = " + (3 >= 3));
        System.out.println("3 == 3       = " + (3 == 3));
        System.out.println("3 != 3       = " + (3 != 3));
        System.out.println("ok && false  = " + (ok && false));  // 与
        System.out.println("ok || false  = " + (ok || false));  // 或
        System.out.println("!ok          = " + (!ok));          // 非

        // 短路求值：&& 左边为 false 时，右边根本不会执行
        int zero = 0;
        boolean safe = (zero != 0) && (10 / zero > 1);   // 不会抛除零异常
        System.out.println("短路求值结果 = " + safe);

        // ═══════════════ 5. 类型转换 ═══════════════
        int a = 100;
        long auto = a;              // 小 → 大，自动提升
        double auto2 = a;           // int → double 也自动（可能丢精度）
        int cut = (int) 3.99;       // 大 → 小，必须强制转换，直接截断小数
        byte wrap = (byte) 200;     // 超出 byte 范围，绕回 -56

        System.out.println("int 100 自动转 long = " + auto);
        System.out.println("int 100 自动转 double = " + auto2);
        System.out.println("(int) 3.99 = " + cut);
        System.out.println("(byte) 200 = " + wrap);

        // 混合运算时，结果自动向"更宽"的类型提升
        System.out.println("1 + 2.0 = " + (1 + 2.0));   // 3.0
        System.out.println("1 + 2L  = " + (1 + 2L));    // 3（long）

        // ═══════════════ 6. 常量 final 与类型推断 var ═══════════════
        // final 表示"只能赋值一次"，习惯上常量名全大写
        final double PI = 3.14;
        double r = 2.0;
        System.out.println("圆面积 = " + (PI * r * r));
        // PI = 3.14159;   // 取消注释看报错：不能对 final 变量赋值

        // var：Java 10+ 的语法糖，编译器根据右边自动推断类型
        var count = 10;                 // 推断为 int
        var name = "Tom";               // 推断为 String
        var numbers = new int[]{1, 2};  // 推断为 int[]
        System.out.println("var 推断：count = " + count + "，name = " + name
                + "，numbers.length = " + numbers.length);
        // 注意：var 只能用在方法内部的局部变量上，不能用于成员变量、方法参数、返回值
    }
}
