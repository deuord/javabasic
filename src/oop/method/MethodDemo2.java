package oop.method;

public class MethodDemo2 {
    public static void main(String[] args){
        int[] arr = {1,4,6,78,7,4,54,6,75,3,646,7,76,4};
        int val = 4;
        int[] result = delete(arr,val);
        for (int i: result) {
            System.out.println(i+"");
        }
    }

    public static int[] delete (int[] arr,int val) {
        //1.算出来有多少个不等于val的值用作新数组的容量
        int count = 0;
        for (int i : arr){
            if (i!=val){
                count++;
            }
        }

        //2.创建新数组、遍历传入的数组、不等于val的添加进新数组
        int[] newArr = new int[count];
        int index =0;
        for (int i:arr){
            if (i!=val){
                newArr[index] = i;
                index++;
            }

        }
        return newArr;
    }

}
