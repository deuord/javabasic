package array;

import java.util.Arrays;
import java.util.Scanner;

public class ArraySearchDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
                int num = sc.nextInt();
                int[] nums = {33,5,22,44,55,33};
        boolean found = false;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == num) {
                System.out.println(i);
                return;  // 找到就直接走人
            }
        }
        System.out.println("未找到数据");

        //最大值
        int[] nums1 = {33,5,22,44,55,};
        int max = nums1[0];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max) max = nums[i];
        }
        System.out.println("最大值"+max);
    }
}
