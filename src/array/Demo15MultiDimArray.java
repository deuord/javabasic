package array;

import java.util.Arrays;

/**
 * 15 · 多维数组
 *
 * 对应：廖雪峰《多维数组》
 * 运行：IDEA 里点 main 左边的绿色三角
 *
 * 本文演示：
 *   1. 二维数组的创建与初始化
 *   2. 双层 for 遍历
 *   3. 不规则二维数组
 *   4. 二维数组的本质：数组的数组
 */
public class Demo15MultiDimArray {

    public static void main(String[] args) {

        // ═══════════════ 1. 创建二维数组：3 行 4 列 ═══════════════
        int[][] grid = new int[3][4];
        grid[0][0] = 1;
        grid[1][2] = 5;
        grid[2][3] = 9;

        // ═══════════════ 2. 直接初始化（更常用） ═══════════════
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("行数 = " + matrix.length);          // 3
        System.out.println("列数 = " + matrix[0].length);       // 3
        System.out.println("matrix[1][2] = " + matrix[1][2]);   // 6

        // ═══════════════ 3. 双层 for 遍历 ═══════════════
        System.out.println("--- 遍历 matrix ---");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // for-each 也可以，行就是"一个一维数组"
        System.out.println("--- for-each ---");
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }

        // ═══════════════ 4. 不规则二维数组：每行长度可以不同 ═══════════════
        int[][] irregular = new int[3][];       // 只定行数，列数先不定
        irregular[0] = new int[]{1};
        irregular[1] = new int[]{2, 3};
        irregular[2] = new int[]{4, 5, 6};
        System.out.println("--- 不规则数组 ---");
        for (int[] row : irregular) {
            System.out.println(Arrays.toString(row));
        }

        // ═══════════════ 5. 本质：二维数组就是"元素是一维数组的数组" ═══════════════
        // int[][] 的类型是 int[] 的数组，所以 matrix[1] 本身就是一个 int[]
        int[] secondRow = matrix[1];
        System.out.println("matrix[1] = " + Arrays.toString(secondRow));

        // ═══════════════ 6. 行列求和 ═══════════════
        int total = 0;
        for (int[] row : matrix) {
            for (int v : row) {
                total += v;
            }
        }
        System.out.println("所有元素之和 = " + total);   // 45
    }
}
