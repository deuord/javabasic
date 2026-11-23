package oop;

/**
 * 工具类（Utility Class）—— 数组工具
 *
 * 对应：黑马 P99「static 修饰成员方法（工具类）」
 *
 * 一个"工具类"要满足三件事：
 *   1. 构造方法写成 private —— 禁止别人 new（工具类不需要对象）
 *   2. 所有方法都加 static —— 直接用 类名.方法名() 调用
 *   3. 有用的方法 public，内部拆出来的零件 private
 *
 * 为什么构造方法要 private：
 *   不写构造方法时，编译器会自动送一个 public 的无参构造。
 *   必须显式写一个 private 的，才能把那个默认版本顶掉。
 *
 * 易错点：
 *   1. 构造方法的名字必须和类名完全一样（写成 ArrUtil 就编译不过）
 *   2. 构造方法没有返回值类型，连 void 都不写
 *   3. 空数组要提前拦住，否则 arr[0] 直接抛 ArrayIndexOutOfBoundsException
 */
public class ArrayUtil {

    // ── 私有构造方法：禁止 new ArrayUtil() ────────────────────────
    private ArrayUtil() {
    }

    // ── 对外方法（public static）──────────────────────────────────

    /** 求最大值。空数组会抛 IllegalArgumentException。 */
    public static int getMax(int[] arr) {
        checkArray(arr);
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    /** 求最小值。 */
    public static int getMin(int[] arr) {
        checkArray(arr);
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    /** 求和。 */
    public static int getSum(int[] arr) {
        checkArray(arr);
        int sum = 0;
        for (int x : arr) {
            sum += x;
        }
        return sum;
    }

    /**
     * 求平均值。
     *
     * 注意返回类型是 double 而不是 int：
     *   如果是 int，3 个数 {1,2,2} 的平均 5/3 会被截断成 1，丢了小数。
     *   写成 (double) sum / arr.length 就不会整数相除丢精度。
     */
    public static double getAvg(int[] arr) {
        return (double) getSum(arr) / arr.length;   // 复用 getSum，别把求和再写一遍
    }

    /** 判断数组里有没有某个值。 */
    public static boolean contains(int[] arr, int target) {
        checkArray(arr);
        for (int x : arr) {
            if (x == target) {
                return true;
            }
        }
        return false;
    }

    /** 打印数组，格式 [1, 2, 3]。 */
    public static void print(int[] arr) {
        checkArray(arr);
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        System.out.println(sb);
    }

    // ── 内部零件（private static）：外面用不到，只是本类自己复用 ──
    /**
     * 校验数组，不合法直接抛异常。
     * 这个方法 private：它只是 getMax/getMin 等方法的公共检查，
     * 外部调不到（调了会报 "checkArray 在 ArrayUtil 中是 private 访问控制"）。
     */
    private static void checkArray(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("数组不能为 null");
        }
        if (arr.length == 0) {
            throw new IllegalArgumentException("数组不能为空");
        }
    }

    // ── 测试用 main（真实项目里工具类不带 main，这里方便你直接运行）──
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 7};

        System.out.print("数组 = ");
        ArrayUtil.print(arr);
        System.out.println("最大值 = " + ArrayUtil.getMax(arr));
        System.out.println("最小值 = " + ArrayUtil.getMin(arr));
        System.out.println("总和  = " + ArrayUtil.getSum(arr));
        System.out.println("平均值 = " + ArrayUtil.getAvg(arr));
        System.out.println("包含 9 = " + ArrayUtil.contains(arr, 9));
        System.out.println("包含 4 = " + ArrayUtil.contains(arr, 4));

        // 平均值的整型陷阱演示
        int[] nums = {1, 2, 2};
        System.out.println("\n{1,2,2} 平均 = " + ArrayUtil.getAvg(nums)
                + "   （不是 1 —— 用 double 接收才不丢小数）");

        // 异常演示
        System.out.println("\n── 空数组演示 ──");
        try {
            ArrayUtil.getMax(new int[]{});
        } catch (IllegalArgumentException e) {
            System.out.println("被拦住：" + e.getMessage());
        }

        // 下面两行会编译报错，想试的话先注释掉上面再打开：
        // ArrayUtil u = new ArrayUtil();          // 错误: ArrayUtil() 在 ArrayUtil 中是 private 访问控制
        // ArrayUtil.checkArray(arr);              // 错误: checkArray 在 ArrayUtil 中是 private 访问控制
    }
}
