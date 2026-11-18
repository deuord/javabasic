package oop;

/**
 * 19 · 方法重载（Overload）
 *
 * 对应：廖雪峰《面向对象编程 → 面向对象基础 → 方法重载》
 *
 * 本节要自己补的内容：
 *   1. 同一个类里，方法名相同、参数列表不同 → 重载
 *   2. 编译器按"参数个数、参数类型"在编译期决定调哪个（静态分派）
 *   3. 重载 vs 重写（Override）：重载同一个类里，重写是子类改父类的方法
 *   4. 可变参数参与重载时容易有歧义，尽量别和固定参数混用
 *
 * 易错点：
 *   - 只有返回值类型不同，不构成重载，编译报错"已在类中定义了方法"
 *   - null 传进来时，编译器可能选不出重载版本（模糊调用）
 */
public class Demo19OverloadDemo {

    public static void main(String[] args) {
        int a =10;
        int b =20;
        System.out.println(getSum(a,b));
    }

    public static double getSum(int a,int b){
        return a+b;
    }
    public static double getSum(int a,double b){
        return a+b;
    }
    public static double getSum(double a,int b){
        return a+b;
    }
}
