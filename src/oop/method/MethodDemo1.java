package oop.method;

import java.util.Random;

public class MethodDemo1 {
    public static void main(String[] args) {
        //获取10个1-100之间的随机数并存入到数组当中，要求保证数据是唯一的
        int[]arr = new int[10];
        Random r = new Random();

        for (int i=0;i<arr.length;){
            int num = r.nextInt(100)+1;

            boolean flag = contains(num,arr,i);

            if (!flag){
                arr[i] = num;
                i++;
            }
        }
        for (int j : arr) {
            System.out.println(j + "");
        }
        System.out.println();
    }

    public static boolean contains(int num,int[]arr,int len){
        for(int i =0;i<len;i++){
            if (arr[i] ==num){
                return true;
            }

        }
        return false;
    }

}
