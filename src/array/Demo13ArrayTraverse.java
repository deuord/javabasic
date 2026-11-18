package array;

import java.util.Arrays;

/**
 * 13 · 遍历数组
 *
 * 对应：廖雪峰《遍历数组》
 * 运行：IDEA 里点 main 左边的绿色三角
 *
 * 本文演示：
 *   1. 三种遍历方式：普通 for、for-each、while
 *   2. 求和、平均值、最大值、最小值
 *   3. 原地反转数组
 */
public class Demo13ArrayTraverse {

    public static void main(String[] args) {

        int[] scores = {90, 85, 77, 100, 62};

        // ═══════════════ 1. 普通 for：需要下标时用它 ═══════════════
        System.out.println("--- 普通 for ---");
        for (int i = 0; i < scores.length; i++) {
            System.out.println("scores[" + i + "] = " + scores[i]);
        }

        // ═══════════════ 2. for-each：只关心元素时用它，最简洁 ═══════════════
        System.out.println("--- for-each ---");
        for (int s : scores) {
            System.out.print(s + " ");
        }
        System.out.println();

        // ═══════════════ 3. while ═══════════════
        System.out.println("--- while ---");
        int i = 0;
        while (i < scores.length) {
            System.out.print(scores[i] + " ");
            i++;
        }
        System.out.println();

        // ═══════════════ 4. 统计：和、平均、最大、最小 ═══════════════
        int sum = 0;
        int max = scores[0];
        int min = scores[0];
        for (int s : scores) {
            sum += s;
            if (s > max) max = s;
            if (s < min) min = s;
        }
        System.out.println("总分 = " + sum);
        System.out.println("平均 = " + (double) sum / scores.length);
        System.out.println("最高 = " + max);
        System.out.println("最低 = " + min);

        // ═══════════════ 5. 原地反转：首尾两个指针往中间走 ═══════════════
        int[] nums = {1, 2, 3, 4, 5};
        System.out.println("反转前 = " + Arrays.toString(nums));
        for (int left = 0, right = nums.length - 1; left < right; left++, right--) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
        }
        System.out.println("反转后 = " + Arrays.toString(nums));

        // ═══════════════ 6. 直接打印数组 ═══════════════
        // 直接 println(数组) 只会打印一串看不懂的地址，必须用 Arrays.toString
        System.out.println("直接打印  = " + nums);                    // [I@1b6d3586
        System.out.println("toString  = " + Arrays.toString(nums));   // [1, 2, 3, 4, 5]
    }
}
