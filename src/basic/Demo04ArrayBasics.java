package basic;

import java.util.Arrays;

/**
 * 04 · 数组类型：创建、访问、长度、引用
 *
 * 对应：廖雪峰《数组类型》
 * 运行：IDEA 里点 main 左边的绿色三角
 *
 * 本文演示：
 *   1. 三种创建数组的写法
 *   2. 下标访问、length、默认值
 *   3. 数组是引用类型（和 Go 的切片完全不一样，注意）
 *   4. 长度固定，不能像 Go 那样 append
 */
public class Demo04ArrayBasics {

    public static void main(String[] args) {

        // ═══════════════ 1. 创建数组的三种写法 ═══════════════
        int[] scores = new int[5];              // 1) 只给长度，元素自动填默认值 0
        int[] nums = {90, 85, 77, 100};         // 2) 直接给元素（最常用）
        int[] copy = new int[]{1, 2, 3};        // 3) 完整写法，new int[] 不能省

        // int a[] 也能编译（C 风格），但 Java 推荐 int[] a，一眼看出是数组
        System.out.println("new int[5]   = " + Arrays.toString(scores));
        System.out.println("字面量       = " + Arrays.toString(nums));
        System.out.println("完整写法     = " + Arrays.toString(copy));
        System.out.println("nums.length  = " + nums.length);

        // ═══════════════ 2. 下标访问与修改 ═══════════════
        // 下标从 0 开始，最后一个元素是 length - 1
        scores[0] = 95;
        scores[4] = 88;
        System.out.println("scores[0] = " + scores[0]);
        System.out.println("scores[4] = " + scores[4]);

        // 越界会抛异常（不是返回 null，也不会自动扩容）
        // scores[5] = 1;   // 取消注释看报错：ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5

        // ═══════════════ 3. 数组是引用类型 ═══════════════
        int[] a = {1, 2, 3};
        int[] b = a;              // b 和 a 指向同一个数组，没有复制
        b[0] = 100;
        System.out.println("b[0]=100 后 a[0] = " + a[0]);    // 100，改的是同一个

        int[] c = a.clone();      // 真正复制一份
        c[0] = 999;
        System.out.println("clone 后 a[0] = " + a[0] + "，c[0] = " + c[0]);

        // ═══════════════ 4. 各类型的默认值 ═══════════════
        System.out.println("int[]     默认 = " + Arrays.toString(new int[3]));       // [0, 0, 0]
        System.out.println("double[]  默认 = " + Arrays.toString(new double[3]));    // [0.0, 0.0, 0.0]
        System.out.println("boolean[] 默认 = " + Arrays.toString(new boolean[3]));   // [false, false, false]
        System.out.println("String[]  默认 = " + Arrays.toString(new String[3]));    // [null, null, null]

        // ═══════════════ 5. 长度固定 ═══════════════
        // Java 数组一旦创建，长度就不能变：没有 append、没有扩容。
        // 需要"能变长"的容器，后面用 ArrayList（集合框架那章）。
        System.out.println("nums.length = " + nums.length);
    }
}
