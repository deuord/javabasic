package basic;

import java.util.Arrays;

/**
 * 03 · 字符与字符串
 *
 * 对应：廖雪峰《字符和字符串》
 * 运行：IDEA 里点 main 左边的绿色三角
 *
 * 本文演示：
 *   1. char：单个字符，单引号，本质是 16 位整数
 *   2. String：不可变对象，双引号
 *   3. == 和 equals 的区别（新手第一大坑）
 *   4. String 最常用的十几个方法
 *   5. 格式化输出和文本块
 */
public class Demo03CharString {

    public static void main(String[] args) {

        // ═══════════════ 1. char：单个字符 ═══════════════
        char c1 = 'A';
        char c2 = '中';
        char c3 = '\n';      // 转义：换行
        char c4 = '\t';      // 转义：制表符
        char c5 = '\'';      // 转义：单引号本身
        char c6 = '\u4e2d';  // Unicode 编码，也是"中"

        System.out.println("c1 = " + c1);
        System.out.println("c2 = " + c2);
        System.out.println("c6 = " + c6);
        System.out.println("c1 + 1 = " + (c1 + 1));              // 66，char 参与运算会变成 int
        System.out.println("(char)(c1+1) = " + (char) (c1 + 1)); // B，转回来
        System.out.println("'中'的编码 = " + (int) c2);          // 20013

        // ═══════════════ 2. String：不可变对象 ═══════════════
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");

        // == 比较的是"是不是同一个对象"，equals 才是比较"内容"
        System.out.println("s1 == s2      : " + (s1 == s2));           // true（同一个常量）
        System.out.println("s1 == s3      : " + (s1 == s3));           // false（new 出来的是新对象）
        System.out.println("s1.equals(s3) : " + s1.equals(s3));        // true（内容相同）
        System.out.println("忽略大小写比较 : " + "HELLO".equalsIgnoreCase(s1));

        // 字符串不可变：所有"修改"方法都返回新字符串，原字符串不变
        String a = "abc";
        a.toUpperCase();                                  // 返回值被丢掉，a 没变
        System.out.println("调完 toUpperCase 后 a = " + a);  // abc
        a = a.toUpperCase();                              // 必须重新赋值
        System.out.println("重新赋值后 a = " + a);           // ABC

        // ═══════════════ 3. 常用方法 ═══════════════
        String s = "  Hello, Java  ";
        System.out.println("length()      = " + s.length());                    // 16，空格也算
        System.out.println("trim()        = [" + s.trim() + "]");                 // 去掉首尾空格
        System.out.println("toUpperCase() = " + s.trim().toUpperCase());
        System.out.println("contains()    = " + s.contains("Java"));             // true
        System.out.println("indexOf()     = " + s.indexOf("Java"));              // 9
        System.out.println("substring()   = " + s.trim().substring(0, 5));       // Hello
        System.out.println("replace()     = " + s.replace("Java", "World"));
        System.out.println("isEmpty()     = " + "".isEmpty());                   // true
        System.out.println("split()       = " + Arrays.toString("a,b,c".split(",")));
        System.out.println("join()        = " + String.join("-", "2026", "11", "10"));
        System.out.println("startsWith()  = " + "Hello".startsWith("He"));

        // 字符串拼接：+ 即可，任意类型都会被转成字符串
        System.out.println("拼接: " + 1 + 2 + 3);      // "123"（从左到右）
        System.out.println("拼接: " + (1 + 2 + 3));    // "6"（先算加法）

        // ═══════════════ 4. 格式化输出 ═══════════════
        // %d 整数  %s 字符串  %f 浮点  %.2f 保留两位  %5d 宽度  %-5s 左对齐  %05d 补零
        System.out.printf("我叫%s，今年%d岁，身高%.2f米%n", "小明", 18, 1.756);
        System.out.printf("编号|%5d|%n", 42);
        System.out.printf("编号|%-5d|%n", 42);
        System.out.printf("编号|%05d|%n", 42);
        System.out.println("String.format = " + String.format("%.2f", 3.14159));

        // ═══════════════ 5. 文本块（多行字符串，Java 15+） ═══════════════
        String block = """
                第一行
                第二行
                第三行""";
        System.out.println("文本块:\n" + block);
    }
}
