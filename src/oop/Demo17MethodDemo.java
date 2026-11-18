package oop;

/**
 * 17 · 方法
 *
 * 对应：廖雪峰《面向对象编程 → 面向对象基础 → 方法》
 * 运行：IDEA 里点 main 左边的绿色三角
 *
 * 本节要自己补的内容：
 *   1. 方法定义的完整语法：修饰符 返回值类型 方法名(参数类型 参数名) { 方法体 }
 *   2. return 的作用；void 方法里 return; 的用法
 *   3. 参数是"值传递"：传基本类型是拷贝，传对象传的是引用的拷贝
 *   4. 可变参数 int... nums（本质是数组）
 *   5. 方法签名 = 方法名 + 参数列表（返回值不算签名的一部分）
 *
 * 易错点：
 *   - Java 没有默认参数、没有命名参数（Go/Python 有）
 *   - 一个方法只能返回一个值，要返回多个就包成数组或对象
 */
public class Demo17MethodDemo {

    public static void main(String[] args) {
        Person ming = new Person();
        ming.setName("Xiao Ming");
        ming.setAge(12);
        System.out.println(ming.getName()+","+ming.getAge());

        System.out.println("sum = " + getSum(10, 20));
    }

    public static int getSum(int a,int b){
       int sum = a+b;
       return sum;
    }
}


class Person {
    private String name;
    private int age;

    public String getName(){
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        if (age < 0 || age > 100) {
            throw new IllegalArgumentException("invalid age value");
        }
        this.age = age;
    }
}