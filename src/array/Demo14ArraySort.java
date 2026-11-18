package array;

import java.util.Arrays;
import java.util.Collections;

/**
 * 14 · 数组排序
 *
 * 对应：廖雪峰《数组排序》
 * 运行：IDEA 里点 main 左边的绿色三角
 *
 * 本文演示：
 *   1. Arrays.sort()：一行搞定升序
 *   2. 手写冒泡排序：理解排序是怎么发生的
 *   3. 降序排列
 *   4. Arrays.binarySearch()：有序数组里二分查找
 *   5. Arrays.copyOf()：复制 / 扩容
 */
public class Demo14ArraySort {

    public static void main(String[] args) {

        // ═══════════════ 1. Arrays.sort：升序，直接改原数组 ═══════════════
        int[] nums = {5, 2, 9, 1, 6};
        System.out.println("排序前 = " + Arrays.toString(nums));
        Arrays.sort(nums);
        System.out.println("排序后 = " + Arrays.toString(nums));   // [1, 2, 5, 6, 9]

        // 字符串按字典序排序
        String[] names = {"Tom", "Alice", "Bob"};
        Arrays.sort(names);
        System.out.println("字符串排序 = " + Arrays.toString(names));   // [Alice, Bob, Tom]

        // ═══════════════ 2. 手写冒泡排序（理解原理，实际用 Arrays.sort） ═══════════════
        int[] data = {5, 2, 9, 1, 6};
        bubbleSort(data);
        System.out.println("冒泡排序 = " + Arrays.toString(data));

        // ═══════════════ 3. 降序：int[] 不能直接降序，要用包装类 Integer[] ═══════════════
        Integer[] boxed = {5, 2, 9, 1, 6};
        Arrays.sort(boxed, Collections.reverseOrder());
        System.out.println("降序 = " + Arrays.toString(boxed));   // [9, 6, 5, 2, 1]

        // ═══════════════ 4. 二分查找：必须先排好序 ═══════════════
        int[] sorted = {1, 2, 5, 6, 9};
        int idx = Arrays.binarySearch(sorted, 6);
        System.out.println("6 的下标 = " + idx);        // 3
        int notFound = Arrays.binarySearch(sorted, 7);
        System.out.println("7 的下标 = " + notFound);   // 负数表示没找到（-插入点-1）

        // ═══════════════ 5. 复制 / 扩容 ═══════════════
        int[] a = {1, 2, 3};
        int[] b = Arrays.copyOf(a, 5);            // 复制并扩容，多出来的位置填 0
        System.out.println("copyOf(a, 5) = " + Arrays.toString(b));   // [1, 2, 3, 0, 0]

        int[] c = Arrays.copyOfRange(a, 1, 3);    // 复制下标 [1, 3)，不含 3
        System.out.println("copyOfRange(a,1,3) = " + Arrays.toString(c));   // [2, 3]
    }

    /** 冒泡排序：相邻两个比较，大的往后挪，一轮下来最大的就沉到最后 */
    static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            boolean swapped = false;
            // 每一轮比较范围缩小 1（最后 i 个已经是有序的）
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;      // 这一轮没发生交换，说明已经有序，提前结束
            }
        }
    }
}
