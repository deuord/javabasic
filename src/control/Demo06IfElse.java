package control;

/**
 * 06 · if 条件判断
 *
 * 对应：廖雪峰《if 判断》
 * 运行：IDEA 里点 main 左边的绿色三角
 *
 * 本文演示：
 *   1. if / if-else / if-else if-else
 *   2. 条件必须是 boolean（不像 C 可以用 0/非 0）
 *   3. 浮点数比较、字符串比较的正确姿势
 *   4. 三元运算符
 */
public class Demo06IfElse {

    public static void main(String[] args) {

        // ═══════════════ 1. 单个 if ═══════════════
        int n = 75;
        if (n >= 60) {
            System.out.println(n + " 分，及格");
        }

        // ═══════════════ 2. if / else ═══════════════
        int age = 17;
        if (age >= 18) {
            System.out.println("已成年");
        } else {
            System.out.println("未成年");
        }

        // ═══════════════ 3. if / else if / else：从上到下，命中一个就结束 ═══════════════
        int score = 86;
        if (score >= 90) {
            System.out.println(score + " → 优秀");
        } else if (score >= 80) {
            System.out.println(score + " → 良好");
        } else if (score >= 60) {
            System.out.println(score + " → 及格");
        } else {
            System.out.println(score + " → 不及格");
        }

        // ═══════════════ 4. 条件必须是 boolean ═══════════════
        // 和 Go 一样，Java 没有"非 0 即真"：
        // if (n) { }        // 编译错误：不兼容的类型: int无法转换为boolean

        // 常见手误：把 == 写成 =
        // if (n = 60) { }   // 编译错误，好在会报错，不会像 C 那样静默出错

        // ═══════════════ 5. 浮点数不要用 == 比较 ═══════════════
        double a = 0.1 + 0.2;
        double b = 0.3;
        System.out.println("a == b ?        " + (a == b));                   // false
        System.out.println("差值 < 1e-6 ?   " + (Math.abs(a - b) < 1e-6));   // true

        // ═══════════════ 6. 字符串比较用 equals，不用 == ═══════════════
        String s = new String("hello");
        System.out.println("s == \"hello\" ?      " + (s == "hello"));         // false
        System.out.println("s.equals(\"hello\") ? " + s.equals("hello"));      // true

        // ═══════════════ 7. 三元运算符：条件 ? 值1 : 值2 ═══════════════
        int x = 10, y = 20;
        int max = x > y ? x : y;
        System.out.println("max = " + max);
        System.out.println("x 是偶数? " + (x % 2 == 0 ? "是" : "否"));

        // ═══════════════ 8. 组合条件 ═══════════════
        boolean isWeekend = true;
        boolean hasMoney = false;
        if (isWeekend && hasMoney) {
            System.out.println("出去玩");
        } else if (isWeekend) {
            System.out.println("在家躺平");
        } else {
            System.out.println("上班");
        }
    }
}
